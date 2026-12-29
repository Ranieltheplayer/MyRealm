package com.rpgmetanoia.example;

import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.persistence.SaveRepository;
import com.rpgmetanoia.example.text.TextGame;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.file.Path;

/** Opens the word-and-typing version of the little RPG. */
public final class TextMain {
    // This class only starts the game, so it does not need to be made into an object.
    private TextMain() {
    }

    /** Connects the keyboard and screen to the text game. */
    public static void main(String[] args) throws IOException {
        // Use the player's save-file name, or use the game's usual name.
        Path savePath = args.length == 0
                ? Path.of("myrealm-example-save.properties")
                : Path.of(args[0]);
        // Make a fresh board, give it a save box, then read and show the game words.
        TextGame game = new TextGame(new GameWorld(), new SaveRepository(savePath));
        game.run(new BufferedReader(new InputStreamReader(System.in)), new PrintWriter(System.out, true));
    }
}
