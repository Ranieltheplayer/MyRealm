package com.rpgmetanoia.example.text;

import com.rpgmetanoia.example.game.Action;
import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.game.Room;
import com.rpgmetanoia.example.persistence.SaveRepository;
import com.rpgmetanoia.example.model.Position;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

/**
 * Runs the little RPG game in a text window.
 *
 * <p>This class reads the player's words, asks the game world to do things,
 * and shows what happened. The game world looks after the rules; this class
 * looks after talking to the player.</p>
 */
public final class TextGame {
    /** The save box that remembers the game and brings it back later. */
    private final SaveRepository saves;

    /**
     * The board and characters in the game right now.
     *
     * <p>When the player loads a saved game, this becomes the saved board.</p>
     */
    private GameWorld world;

    /**
     * Gets the game ready with a board and a save box.
     *
     * @param world the board where the game starts
     * @param saves the box that remembers saved games
     * @throws IllegalArgumentException if the board or save box is missing
     */
    public TextGame(GameWorld world, SaveRepository saves) {
        // We need both things to play. Stop now if either one is missing.
        if (world == null || saves == null) {
            throw new IllegalArgumentException("World and save repository are required.");
        }
        this.world = world;
        this.saves = saves;
    }

    /**
     * Starts the game and waits for the player to type commands.
     *
     * <p>The game is given a place to read words and a place to write messages.
     * This also makes it easy for a test to pretend to be a player.</p>
     *
     * @param input where the player's words come from
     * @param output where the game's messages go
     * @throws IOException if the game cannot read the next line
     * @throws IllegalArgumentException if the input or output place is missing
     */
    public void run(BufferedReader input, PrintWriter output) throws IOException {
        // We need both places: one to read and one to write.
        if (input == null || output == null) {
            throw new IllegalArgumentException("Input and output are required.");
        }

        // Say hello, show a hint, and draw the board before play begins.
        output.println("MyRealm - Text RPG");
        output.println("Type 'help' for commands.");
        printMap(output);

        String line;
        while (true) {
            // Ask for a command and show the prompt right away.
            output.print("> ");
            output.flush();
            line = input.readLine();
            if (line == null) {
                // No more words are coming, so say goodbye and stop.
                output.println();
                output.println("End of input. Goodbye.");
                return;
            }
            // Stop playing if the player typed "quit" or "exit".
            if (!execute(line, output)) {
                return;
            }
        }
    }

    /**
     * Looks at one line of words and chooses what the game should do.
     *
     * <p>Big and little letters mean the same thing. Extra spaces do not matter.
     * The move command can have a direction after it; other commands cannot.</p>
     *
     * @param line the words the player typed
     * @param output where to write the answer
     * @return false to stop the game, or true to keep playing
     */
    private boolean execute(String line, PrintWriter output) {
        // Clean the words so "NORTH" and "north" work the same way on every computer.
        String normalized = line.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            // If the player typed nothing, just ask again.
            return true;
        }
        // Break the words apart. One space or many spaces work the same.
        String[] words = normalized.split("\\s+");
        String command = words[0];
        if (words.length > 2 || (words.length == 2 && !"move".equals(command))) {
            output.println("That command takes no extra arguments. Type 'help' for commands.");
            return true;
        }

        // Match the first word to a game command. Short words like "n" also work.
        switch (command) {
            case "help" -> printHelp(output);
            case "look" -> printMap(output);
            case "status" -> printStatus(output);
            case "move" -> move(words, output);
            case "north", "n" -> perform(Action.MOVE_UP, output);
            case "south", "s" -> perform(Action.MOVE_DOWN, output);
            case "west", "w" -> perform(Action.MOVE_LEFT, output);
            case "east", "e" -> perform(Action.MOVE_RIGHT, output);
            case "pickup", "take" -> perform(Action.INTERACT, output);
            case "drink" -> perform(Action.DRINK_POTION, output);
            case "attack" -> perform(Action.ATTACK, output);
            case "save" -> save(output);
            case "load" -> load(output);
            case "quit", "exit" -> {
                output.println("Goodbye.");
                return false;
            }
            default -> output.println("Unknown command. Type 'help' for commands.");
        }
        return true;
    }

    /**
     * Moves the player in the direction they named.
     *
     * <p>The short directions work here too. After picking a direction, we use
     * the same helper as the other move commands.</p>
     */
    private void move(String[] words, PrintWriter output) {
        if (words.length != 2) {
            output.println("Use 'move north', 'move south', 'move east', or 'move west'.");
            return;
        }
        switch (words[1]) {
            case "north", "n" -> perform(Action.MOVE_UP, output);
            case "south", "s" -> perform(Action.MOVE_DOWN, output);
            case "west", "w" -> perform(Action.MOVE_LEFT, output);
            case "east", "e" -> perform(Action.MOVE_RIGHT, output);
            default -> output.println("Unknown direction. Choose north, south, east, or west.");
        }
    }

    /**
     * Asks the game to do one thing, then tells the player what happened.
     *
     * <p>The game world follows the rules. This helper shows the answer and
     * the player's new health and position.</p>
     */
    private void perform(Action action, PrintWriter output) {
        world.perform(action);
        output.println(world.message());
        printStatus(output);
    }

    /** Puts the current game in the save box and tells the player if it worked. */
    private void save(PrintWriter output) {
        try {
            saves.save(world);
            output.println("Game saved.");
        } catch (IOException exception) {
            // Tell the truth if the game could not be saved.
            output.println("Save failed: " + exception.getMessage());
        }
    }

    /**
     * Gets a game from the save box and uses it as the current game.
     *
     * <p>Then show the message and the player's status from that saved game.</p>
     */
    private void load(PrintWriter output) {
        try {
            world = saves.load();
            output.println(world.message());
            printStatus(output);
        } catch (IOException exception) {
            output.println("Load failed: " + exception.getMessage());
        }
    }

    /**
     * Draws the room with little marks, then shows the player's status.
     *
     * <p>Each spot gets one mark. The player is drawn first, then the slime
     * or potion, and then the floor or wall underneath.</p>
     */
    private void printMap(PrintWriter output) {
        output.println("Map: @ you, S slime, ! potion, # wall, . floor");
        // y picks a row, like counting lines on a page.
        for (int y = 0; y < Room.HEIGHT; y++) {
            // Put all the marks for this row together before showing it.
            StringBuilder row = new StringBuilder(Room.WIDTH);
            for (int x = 0; x < Room.WIDTH; x++) {
                // x picks a spot in the row. Together, x and y tell us which spot it is.
                Position tile = new Position(x, y);
                // If the player is here, show the player.
                if (tile.equals(world.player().position())) {
                    row.append('@');
                // Show a slime only while it is still alive.
                } else if (world.slime().isAlive() && tile.equals(world.slime().position())) {
                    row.append('S');
                // Show a potion only while it is still there to pick up.
                } else if (world.potionAvailable() && tile.equals(world.potionPosition())) {
                    row.append('!');
                // If nothing else is here, show floor or wall.
                } else if (world.room().isWalkable(tile)) {
                    row.append('.');
                } else {
                    row.append('#');
                }
            }
            output.println(row);
        }
        // Show the player's new status under the map.
        printStatus(output);
    }

    /**
     * Shows where the player is, how much health they have, and how many potions remain.
     *
     * <p>The slime's health is shown while it is alive. Otherwise, the game
     * says that the slime was defeated.</p>
     */
    private void printStatus(PrintWriter output) {
        output.printf("Position (%d,%d) | HP %d/%d | Potions %d | Slime %s%n",
                world.player().position().x(),
                world.player().position().y(),
                world.player().health(),
                world.player().maximumHealth(),
                world.player().potions(),
                world.slime().isAlive() ? world.slime().health() + " HP" : "defeated");
    }

    /** Shows the player the words they can type and a couple of helpful tips. */
    private static void printHelp(PrintWriter output) {
        output.println("Commands: north/south/east/west (or n/s/e/w), move <direction>,");
        output.println("          look, pickup, drink, attack, status, save, load, help, quit");
        output.println("Stand on the potion (!) and use 'pickup'. Attack the slime (S) from next to it.");
    }
}
