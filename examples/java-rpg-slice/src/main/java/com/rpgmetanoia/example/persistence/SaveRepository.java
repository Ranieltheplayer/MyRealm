package com.rpgmetanoia.example.persistence;

import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.game.WorldSnapshot;
import com.rpgmetanoia.example.model.Position;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

public final class SaveRepository {
    private static final String SCHEMA_VERSION = "1";

    private final Path savePath;

    public SaveRepository(Path savePath) {
        if (savePath == null) {
            throw new IllegalArgumentException("Save path cannot be null.");
        }
        this.savePath = savePath.toAbsolutePath().normalize();
    }

    public void save(GameWorld world) throws IOException {
        if (world == null) {
            throw new IllegalArgumentException("Game world cannot be null.");
        }
        WorldSnapshot snapshot = world.snapshot();
        Properties properties = new Properties();
        properties.setProperty("schemaVersion", SCHEMA_VERSION);
        properties.setProperty("player.x", Integer.toString(snapshot.playerPosition().x()));
        properties.setProperty("player.y", Integer.toString(snapshot.playerPosition().y()));
        properties.setProperty("player.health", Integer.toString(snapshot.playerHealth()));
        properties.setProperty("player.potions", Integer.toString(snapshot.potions()));
        properties.setProperty("slime.x", Integer.toString(snapshot.slimePosition().x()));
        properties.setProperty("slime.y", Integer.toString(snapshot.slimePosition().y()));
        properties.setProperty("slime.health", Integer.toString(snapshot.slimeHealth()));
        properties.setProperty("potion.available", Boolean.toString(snapshot.potionAvailable()));

        Path parent = savePath.getParent();
        Files.createDirectories(parent);
        Path temporaryFile = Files.createTempFile(parent, "myrealm-save-", ".tmp");
        try {
            try (OutputStream output = Files.newOutputStream(temporaryFile)) {
                properties.store(output, "MyRealm example save");
            }
            try {
                Files.move(temporaryFile, savePath,
                        StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temporaryFile, savePath, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }

    public GameWorld load() throws IOException {
        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(savePath)) {
            properties.load(input);
        }
        String version = required(properties, "schemaVersion");
        if (!SCHEMA_VERSION.equals(version)) {
            throw new IOException("Unsupported save schema version: " + version);
        }

        try {
            WorldSnapshot snapshot = new WorldSnapshot(
                    new Position(integer(properties, "player.x"), integer(properties, "player.y")),
                    integer(properties, "player.health"),
                    integer(properties, "player.potions"),
                    new Position(integer(properties, "slime.x"), integer(properties, "slime.y")),
                    integer(properties, "slime.health"),
                    strictBoolean(properties, "potion.available"));
            return GameWorld.restore(snapshot);
        } catch (IllegalArgumentException exception) {
            throw new IOException("Save data is invalid: " + exception.getMessage(), exception);
        }
    }

    private static int integer(Properties properties, String key) throws IOException {
        String value = required(properties, key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IOException("Save property '" + key + "' must be an integer.", exception);
        }
    }

    private static boolean strictBoolean(Properties properties, String key) throws IOException {
        String value = required(properties, key);
        if (!"true".equals(value) && !"false".equals(value)) {
            throw new IOException("Save property '" + key + "' must be true or false.");
        }
        return Boolean.parseBoolean(value);
    }

    private static String required(Properties properties, String key) throws IOException {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IOException("Save is missing required property '" + key + "'.");
        }
        return value;
    }
}
