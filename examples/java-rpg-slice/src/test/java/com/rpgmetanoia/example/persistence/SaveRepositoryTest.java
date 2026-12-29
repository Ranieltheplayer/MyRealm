package com.rpgmetanoia.example.persistence;

import com.rpgmetanoia.example.game.Action;
import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.model.Position;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Checks that saved games can be brought back safely. */
class SaveRepositoryTest {
    // JUnit gives each test a clean little folder for its save files.
    @TempDir
    Path temporaryDirectory;

    @Test
    /** Saving and loading should bring back the same important game pieces. */
    void saveAndLoadRoundTripModelState() throws IOException {
        Path savePath = temporaryDirectory.resolve("game.properties");
        SaveRepository repository = new SaveRepository(savePath);
        GameWorld original = new GameWorld();
        // Make a few changes so the test can check more than a brand-new game.
        original.perform(Action.MOVE_RIGHT);
        original.perform(Action.MOVE_RIGHT);
        original.perform(Action.INTERACT);

        repository.save(original);
        GameWorld loaded = repository.load();

        // The loaded hero and potion should match the game we saved.
        assertEquals(original.player().position(), loaded.player().position());
        assertEquals(original.player().health(), loaded.player().health());
        assertEquals(original.player().potions(), loaded.player().potions());
        assertEquals(original.potionAvailable(), loaded.potionAvailable());
        assertTrue(Files.exists(savePath));
    }

    @Test
    /** Broken save words should cause a clear error, not a pretend good game. */
    void invalidSaveDataProducesAnExplicitError() throws IOException {
        Path savePath = temporaryDirectory.resolve("invalid.properties");
        Files.writeString(savePath, """
                schemaVersion=1
                player.x=4
                player.y=3
                player.health=10
                player.potions=0
                slime.x=7
                slime.y=4
                slime.health=6
                potion.available=false
                """);

        SaveRepository repository = new SaveRepository(savePath);
        // The hero is inside a wall, so the saved board pieces are not allowed.
        IOException exception = assertThrows(IOException.class, repository::load);
        assertTrue(exception.getMessage().contains("invalid"));
    }

    @Test
    /** Loading should remember where both characters were and how much health they had. */
    void saveRestoresEntitiesAtTheirPersistedPositions() throws IOException {
        Path savePath = temporaryDirectory.resolve("position.properties");
        GameWorld original = GameWorld.restore(new com.rpgmetanoia.example.game.WorldSnapshot(
                new Position(2, 2), 8, 0, new Position(7, 4), 3, false));
        SaveRepository repository = new SaveRepository(savePath);
        repository.save(original);

        GameWorld loaded = repository.load();
        assertEquals(new Position(2, 2), loaded.player().position());
        assertEquals(3, loaded.slime().health());
        assertEquals(8, loaded.player().health());
        assertFalse(loaded.potionAvailable());
    }
}
