package com.rpgmetanoia.example.text;

import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.model.Position;
import com.rpgmetanoia.example.persistence.SaveRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Checks that typed words make the text game behave as expected. */
class TextGameTest {
    // Each test gets its own clean folder for save files.
    @TempDir
    Path temporaryDirectory;

    @Test
    /** The hero can walk to the potion, pick it up, and save the game. */
    void textCommandsMovePickUpAndSaveGameState() throws IOException {
        Path savePath = temporaryDirectory.resolve("console-save.properties");
        StringWriter transcript = new StringWriter();
        TextGame game = new TextGame(new GameWorld(), new SaveRepository(savePath));

        // Pretend the player typed these commands one after another.
        game.run(reader("east\neast\npickup\nsave\nquit\n"), new PrintWriter(transcript, true));

        // Check both the saved game and the words shown to the player.
        GameWorld saved = new SaveRepository(savePath).load();
        assertEquals(new Position(3, 1), saved.player().position());
        assertEquals(1, saved.player().potions());
        assertTrue(transcript.toString().contains("Picked up a healing potion."));
        assertTrue(transcript.toString().contains("Game saved."));
    }

    @Test
    /** A wrong word should not stop play, and loading should bring back the saved hero. */
    void loadCommandRestoresStateAndUnknownCommandsKeepTheSessionUsable() throws IOException {
        Path savePath = temporaryDirectory.resolve("console-save.properties");
        SaveRepository repository = new SaveRepository(savePath);
        GameWorld saved = new GameWorld();
        saved.player().moveTo(new Position(2, 2));
        repository.save(saved);

        StringWriter transcript = new StringWriter();
        TextGame game = new TextGame(new GameWorld(), repository);
        // Try a made-up word, then load and ask for the hero's status.
        game.run(reader("teleport\nload\nstatus\nquit\n"), new PrintWriter(transcript, true));

        assertTrue(transcript.toString().contains("Unknown command."));
        assertTrue(transcript.toString().contains("Game loaded."));
        assertTrue(transcript.toString().contains("Position (2,2)"));
    }

    /** Turns pretend typed words into the same kind of input the game reads. */
    private static BufferedReader reader(String commands) {
        return new BufferedReader(new StringReader(commands));
    }
}
