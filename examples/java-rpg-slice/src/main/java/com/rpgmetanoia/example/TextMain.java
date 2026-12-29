package com.rpgmetanoia.example;

import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.persistence.SaveRepository;
import com.rpgmetanoia.example.text.TextGame;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.file.Path;

public final class TextMain {
    private TextMain() {
    }

    public static void main(String[] args) throws IOException {
        Path savePath = args.length == 0
                ? Path.of("myrealm-example-save.properties")
                : Path.of(args[0]);
        TextGame game = new TextGame(new GameWorld(), new SaveRepository(savePath));
        game.run(new BufferedReader(new InputStreamReader(System.in)), new PrintWriter(System.out, true));
    }
}
