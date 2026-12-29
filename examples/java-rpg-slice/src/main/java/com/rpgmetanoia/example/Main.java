package com.rpgmetanoia.example;

import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.persistence.SaveRepository;
import com.rpgmetanoia.example.ui.GamePanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import java.nio.file.Path;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        Path savePath = args.length == 0
                ? Path.of("myrealm-example-save.properties")
                : Path.of(args[0]);
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("MyRealm - Java RPG Slice");
            window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            window.setContentPane(new GamePanel(new GameWorld(), new SaveRepository(savePath)));
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
