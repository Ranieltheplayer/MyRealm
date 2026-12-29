package com.rpgmetanoia.example;

import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.persistence.SaveRepository;
import com.rpgmetanoia.example.ui.GamePanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import java.nio.file.Path;

/** Opens the picture-window version of the little RPG. */
public final class Main {
    // The window starts the game, so no one needs to make a Main object.
    private Main() {
    }

    /** Gets the save-file name and asks Java to open the game window. */
    public static void main(String[] args) {
        // Use the first name the player gives us, or pick a friendly default.
        Path savePath = args.length == 0
                ? Path.of("myrealm-example-save.properties")
                : Path.of(args[0]);
        // Swing wants window work to happen on its special window-making thread.
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("MyRealm - Java RPG Slice");
            window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            // Put the game board inside the window and give it a save box.
            window.setContentPane(new GamePanel(new GameWorld(), new SaveRepository(savePath)));
            window.pack();
            window.setLocationRelativeTo(null);
            // Now show the ready-to-play window.
            window.setVisible(true);
        });
    }
}
