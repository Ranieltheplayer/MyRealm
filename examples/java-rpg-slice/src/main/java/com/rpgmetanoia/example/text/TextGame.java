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

public final class TextGame {
    private final SaveRepository saves;
    private GameWorld world;

    public TextGame(GameWorld world, SaveRepository saves) {
        if (world == null || saves == null) {
            throw new IllegalArgumentException("World and save repository are required.");
        }
        this.world = world;
        this.saves = saves;
    }

    public void run(BufferedReader input, PrintWriter output) throws IOException {
        if (input == null || output == null) {
            throw new IllegalArgumentException("Input and output are required.");
        }
        output.println("MyRealm - Text RPG");
        output.println("Type 'help' for commands.");
        printMap(output);

        String line;
        while (true) {
            output.print("> ");
            output.flush();
            line = input.readLine();
            if (line == null) {
                output.println();
                output.println("End of input. Goodbye.");
                return;
            }
            if (!execute(line, output)) {
                return;
            }
        }
    }

    private boolean execute(String line, PrintWriter output) {
        String normalized = line.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            return true;
        }
        String[] words = normalized.split("\\s+");
        String command = words[0];
        if (words.length > 2 || (words.length == 2 && !"move".equals(command))) {
            output.println("That command takes no extra arguments. Type 'help' for commands.");
            return true;
        }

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

    private void perform(Action action, PrintWriter output) {
        world.perform(action);
        output.println(world.message());
        printStatus(output);
    }

    private void save(PrintWriter output) {
        try {
            saves.save(world);
            output.println("Game saved.");
        } catch (IOException exception) {
            output.println("Save failed: " + exception.getMessage());
        }
    }

    private void load(PrintWriter output) {
        try {
            world = saves.load();
            output.println(world.message());
            printStatus(output);
        } catch (IOException exception) {
            output.println("Load failed: " + exception.getMessage());
        }
    }

    private void printMap(PrintWriter output) {
        output.println("Map: @ you, S slime, ! potion, # wall, . floor");
        for (int y = 0; y < Room.HEIGHT; y++) {
            StringBuilder row = new StringBuilder(Room.WIDTH);
            for (int x = 0; x < Room.WIDTH; x++) {
                Position tile = new Position(x, y);
                if (tile.equals(world.player().position())) {
                    row.append('@');
                } else if (world.slime().isAlive() && tile.equals(world.slime().position())) {
                    row.append('S');
                } else if (world.potionAvailable() && tile.equals(world.potionPosition())) {
                    row.append('!');
                } else if (world.room().isWalkable(tile)) {
                    row.append('.');
                } else {
                    row.append('#');
                }
            }
            output.println(row);
        }
        printStatus(output);
    }

    private void printStatus(PrintWriter output) {
        output.printf("Position (%d,%d) | HP %d/%d | Potions %d | Slime %s%n",
                world.player().position().x(),
                world.player().position().y(),
                world.player().health(),
                world.player().maximumHealth(),
                world.player().potions(),
                world.slime().isAlive() ? world.slime().health() + " HP" : "defeated");
    }

    private static void printHelp(PrintWriter output) {
        output.println("Commands: north/south/east/west (or n/s/e/w), move <direction>,");
        output.println("          look, pickup, drink, attack, status, save, load, help, quit");
        output.println("Stand on the potion (!) and use 'pickup'. Attack the slime (S) from next to it.");
    }
}
