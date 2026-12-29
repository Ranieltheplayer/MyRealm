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

/**
 * Writes a game onto the computer and reads it back later.
 *
 * <p>The save is a small text file. It stores the important game pieces,
 * like the hero's spot and health, so the game can be put back together.</p>
 */
public final class SaveRepository {
    // Change this number if the shape of the save file changes in a later game.
    private static final String SCHEMA_VERSION = "1";

    // This is the file where the game keeps its saved notes.
    private final Path savePath;

    /** Remembers where this game should put its save file. */
    public SaveRepository(Path savePath) {
        if (savePath == null) {
            throw new IllegalArgumentException("Save path cannot be null.");
        }
        // Turn it into one clear, full file name.
        this.savePath = savePath.toAbsolutePath().normalize();
    }

    /**
     * Writes the important game pieces into the save file.
     *
     * <p>First it writes a temporary file, then it swaps that file into place.
     * This helps avoid leaving a half-written save if something goes wrong.</p>
     */
    public void save(GameWorld world) throws IOException {
        if (world == null) {
            throw new IllegalArgumentException("Game world cannot be null.");
        }
        // Copy only the pieces needed to rebuild the game.
        WorldSnapshot snapshot = world.snapshot();
        Properties properties = new Properties();
        // Give each saved piece a name so it can be found when loading.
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
        // Make the folder first in case this is the first time saving.
        Files.createDirectories(parent);
        Path temporaryFile = Files.createTempFile(parent, "myrealm-save-", ".tmp");
        try {
            // Put all the named game pieces into the temporary file.
            try (OutputStream output = Files.newOutputStream(temporaryFile)) {
                properties.store(output, "MyRealm example save");
            }
            try {
                // Replace the old save in one quick move when the computer allows it.
                Files.move(temporaryFile, savePath,
                        StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                // Some places cannot do a one-step move, so use a regular move instead.
                Files.move(temporaryFile, savePath, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            // Remove the temporary note whether saving worked or not.
            Files.deleteIfExists(temporaryFile);
        }
    }

    /** Reads a save file and builds a game from the pieces inside it. */
    public GameWorld load() throws IOException {
        Properties properties = new Properties();
        // Open and read the saved words.
        try (InputStream input = Files.newInputStream(savePath)) {
            properties.load(input);
        }
        String version = required(properties, "schemaVersion");
        if (!SCHEMA_VERSION.equals(version)) {
            // Do not guess how to read a save made in a different format.
            throw new IOException("Unsupported save schema version: " + version);
        }

        try {
            // Put the saved numbers and spots back into a small snapshot.
            WorldSnapshot snapshot = new WorldSnapshot(
                    new Position(integer(properties, "player.x"), integer(properties, "player.y")),
                    integer(properties, "player.health"),
                    integer(properties, "player.potions"),
                    new Position(integer(properties, "slime.x"), integer(properties, "slime.y")),
                    integer(properties, "slime.health"),
                    strictBoolean(properties, "potion.available"));
            // Let the game check that these saved pieces can really go on its board.
            return GameWorld.restore(snapshot);
        } catch (IllegalArgumentException exception) {
            throw new IOException("Save data is invalid: " + exception.getMessage(), exception);
        }
    }

    /** Reads one saved word and checks that it is a whole number. */
    private static int integer(Properties properties, String key) throws IOException {
        String value = required(properties, key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IOException("Save property '" + key + "' must be an integer.", exception);
        }
    }

    /** Reads one saved word and accepts only the words "true" or "false". */
    private static boolean strictBoolean(Properties properties, String key) throws IOException {
        String value = required(properties, key);
        if (!"true".equals(value) && !"false".equals(value)) {
            throw new IOException("Save property '" + key + "' must be true or false.");
        }
        return Boolean.parseBoolean(value);
    }

    /** Finds a saved word and reports a clear error if it is missing or empty. */
    private static String required(Properties properties, String key) throws IOException {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IOException("Save is missing required property '" + key + "'.");
        }
        return value;
    }
}
