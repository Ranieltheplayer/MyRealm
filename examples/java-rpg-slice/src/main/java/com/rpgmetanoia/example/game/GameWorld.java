package com.rpgmetanoia.example.game;

import com.rpgmetanoia.example.model.Player;
import com.rpgmetanoia.example.model.Position;
import com.rpgmetanoia.example.model.Slime;

/**
 * Holds the board, hero, slime, and potion, and makes sure the game rules are followed.
 *
 * <p>For example, this class decides whether a step is blocked and whether a
 * potion can heal the hero. The window and text game ask this class to play.</p>
 */
public final class GameWorld {
    /** The hero starts with ten health points. */
    public static final int PLAYER_MAX_HEALTH = 10;
    /** The slime starts with six health points. */
    public static final int SLIME_MAX_HEALTH = 6;
    /** One potion can give back up to five health points. */
    public static final int POTION_HEALING = 5;
    /** Each hero hit takes three health points from the slime. */
    public static final int PLAYER_ATTACK_DAMAGE = 3;
    /** A slime that survives a hit takes one health point from the hero. */
    public static final int SLIME_ATTACK_DAMAGE = 1;

    // These are the starting spots, counted from the top-left corner of the board.
    private static final Position START_POSITION = new Position(1, 1);
    private static final Position POTION_POSITION = new Position(3, 1);
    private static final Position SLIME_POSITION = new Position(7, 4);

    // These objects hold the pieces of the game.
    private final Room room;
    private final Player player;
    private final Slime slime;
    // The potion disappears from the board after the hero picks it up.
    private boolean potionAvailable;
    // This clock makes the characters wiggle a little in the picture window.
    private double animationTime;
    // The latest words the game wants to show the player.
    private String message;

    /** Makes a brand-new game with the hero, slime, and potion in their starting spots. */
    public GameWorld() {
        this(new Room(), new Player(START_POSITION, PLAYER_MAX_HEALTH, 0),
                new Slime(SLIME_POSITION, SLIME_MAX_HEALTH), true, "Find the potion and slime.");
    }

    // Loading a saved game uses this helper to put its pieces back on the board.
    private GameWorld(
            Room room,
            Player player,
            Slime slime,
            boolean potionAvailable,
            String message) {
        this.room = room;
        this.player = player;
        this.slime = slime;
        this.potionAvailable = potionAvailable;
        this.message = message;
    }

    /**
     * Lets the game clock tick and, if there is a command, lets the hero try it.
     *
     * @param deltaSeconds how much time passed
     * @param action the thing the player wants to do, or nothing
     */
    public void update(double deltaSeconds, Action action) {
        if (!Double.isFinite(deltaSeconds) || deltaSeconds < 0) {
            throw new IllegalArgumentException("Elapsed time must be finite and non-negative.");
        }
        // The picture uses this clock to make the hero and slime gently move.
        animationTime += deltaSeconds;
        if (action != null) {
            perform(action);
        }
    }

    /** Tries one player command and changes the board only when the rules allow it. */
    public void perform(Action action) {
        if (action == null) {
            throw new IllegalArgumentException("Action cannot be null.");
        }
        // A hero with no health cannot take another turn.
        if (!player.isAlive()) {
            message = "You are defeated. Load a save to try again.";
            return;
        }
        // Send each command to the little rule that knows how to handle it.
        switch (action) {
            case MOVE_UP -> move(0, -1);
            case MOVE_DOWN -> move(0, 1);
            case MOVE_LEFT -> move(-1, 0);
            case MOVE_RIGHT -> move(1, 0);
            case INTERACT -> interact();
            case ATTACK -> attack();
            case DRINK_POTION -> drinkPotion();
        }
    }

    /** Gives the board so the game can draw it. */
    public Room room() {
        return room;
    }

    /** Gives the hero so the game can show and update them. */
    public Player player() {
        return player;
    }

    /** Gives the slime so the game can show and update it. */
    public Slime slime() {
        return slime;
    }

    /** Tells where the potion first appears. */
    public Position potionPosition() {
        return POTION_POSITION;
    }

    /** Tells whether the potion is still waiting on the floor. */
    public boolean potionAvailable() {
        return potionAvailable;
    }

    /** Tells how long the little picture animations have been moving. */
    public double animationTime() {
        return animationTime;
    }

    /** Tells the game what words to show after the last command. */
    public String message() {
        return message;
    }

    /** Makes a small copy of the important game pieces for saving. */
    public WorldSnapshot snapshot() {
        return new WorldSnapshot(
                player.position(),
                player.health(),
                player.potions(),
                slime.position(),
                slime.health(),
                potionAvailable);
    }

    /**
     * Builds a game from saved pieces, but only if they can fit on the board.
     *
     * @param snapshot the hero, slime, and potion details to put back
     * @return a ready-to-play game using those details
     */
    public static GameWorld restore(WorldSnapshot snapshot) {
        if (snapshot == null) {
            throw new IllegalArgumentException("Save data cannot be null.");
        }
        // Check the saved spots before putting anyone on the board.
        Room room = new Room();
        if (snapshot.playerPosition() == null || snapshot.slimePosition() == null
                || !room.isWalkable(snapshot.playerPosition())
                || !room.isWalkable(snapshot.slimePosition())
                || snapshot.playerPosition().equals(snapshot.slimePosition())) {
            throw new IllegalArgumentException("Saved entity positions are invalid.");
        }
        // Check that health and potion counts are possible in this game.
        if (snapshot.playerHealth() < 0 || snapshot.playerHealth() > PLAYER_MAX_HEALTH
                || snapshot.potions() < 0
                || snapshot.slimeHealth() < 0 || snapshot.slimeHealth() > SLIME_MAX_HEALTH) {
            throw new IllegalArgumentException("Saved health or inventory values are invalid.");
        }
        return new GameWorld(
                room,
                new Player(snapshot.playerPosition(), snapshot.playerHealth(), snapshot.potions()),
                new Slime(snapshot.slimePosition(), snapshot.slimeHealth()),
                snapshot.potionAvailable(),
                "Game loaded.");
    }

    // Take one step only when the next spot is open.
    private void move(int dx, int dy) {
        Position destination = new Position(player.position().x() + dx, player.position().y() + dy);
        if (!room.isWalkable(destination) || (slime.isAlive() && destination.equals(slime.position()))) {
            message = "That way is blocked.";
            return;
        }
        player.moveTo(destination);
        message = "Moved.";
    }

    // A potion can be picked up only when the hero is standing on it.
    private void interact() {
        if (potionAvailable && player.position().equals(POTION_POSITION)) {
            player.addPotion();
            potionAvailable = false;
            message = "Picked up a healing potion.";
        } else {
            message = "There is nothing to pick up here.";
        }
    }

    // A potion is useful only if the hero is hurt and has one to drink.
    private void drinkPotion() {
        if (player.health() == PLAYER_MAX_HEALTH) {
            message = "Health is already full.";
        } else if (player.consumePotion()) {
            player.heal(POTION_HEALING);
            message = "Drank a potion.";
        } else {
            message = "You have no potions.";
        }
    }

    // The hero must stand next to the slime. A slime that lives hits back.
    private void attack() {
        if (!slime.isAlive()) {
            message = "The slime is already defeated.";
            return;
        }
        if (player.position().manhattanDistance(slime.position()) != 1) {
            message = "Move next to the slime to attack.";
            return;
        }
        slime.damage(PLAYER_ATTACK_DAMAGE);
        if (slime.isAlive()) {
            player.damage(SLIME_ATTACK_DAMAGE);
            message = "You hit the slime; it hits back.";
        } else {
            message = "The slime is defeated.";
        }
    }
}
