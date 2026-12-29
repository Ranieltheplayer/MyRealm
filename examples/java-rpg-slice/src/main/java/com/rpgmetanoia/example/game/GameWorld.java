package com.rpgmetanoia.example.game;

import com.rpgmetanoia.example.model.Player;
import com.rpgmetanoia.example.model.Position;
import com.rpgmetanoia.example.model.Slime;

public final class GameWorld {
    public static final int PLAYER_MAX_HEALTH = 10;
    public static final int SLIME_MAX_HEALTH = 6;
    public static final int POTION_HEALING = 5;
    public static final int PLAYER_ATTACK_DAMAGE = 3;
    public static final int SLIME_ATTACK_DAMAGE = 1;

    private static final Position START_POSITION = new Position(1, 1);
    private static final Position POTION_POSITION = new Position(3, 1);
    private static final Position SLIME_POSITION = new Position(7, 4);

    private final Room room;
    private final Player player;
    private final Slime slime;
    private boolean potionAvailable;
    private double animationTime;
    private String message;

    public GameWorld() {
        this(new Room(), new Player(START_POSITION, PLAYER_MAX_HEALTH, 0),
                new Slime(SLIME_POSITION, SLIME_MAX_HEALTH), true, "Find the potion and slime.");
    }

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

    public void update(double deltaSeconds, Action action) {
        if (!Double.isFinite(deltaSeconds) || deltaSeconds < 0) {
            throw new IllegalArgumentException("Elapsed time must be finite and non-negative.");
        }
        animationTime += deltaSeconds;
        if (action != null) {
            perform(action);
        }
    }

    public void perform(Action action) {
        if (action == null) {
            throw new IllegalArgumentException("Action cannot be null.");
        }
        if (!player.isAlive()) {
            message = "You are defeated. Load a save to try again.";
            return;
        }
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

    public Room room() {
        return room;
    }

    public Player player() {
        return player;
    }

    public Slime slime() {
        return slime;
    }

    public Position potionPosition() {
        return POTION_POSITION;
    }

    public boolean potionAvailable() {
        return potionAvailable;
    }

    public double animationTime() {
        return animationTime;
    }

    public String message() {
        return message;
    }

    public WorldSnapshot snapshot() {
        return new WorldSnapshot(
                player.position(),
                player.health(),
                player.potions(),
                slime.position(),
                slime.health(),
                potionAvailable);
    }

    public static GameWorld restore(WorldSnapshot snapshot) {
        if (snapshot == null) {
            throw new IllegalArgumentException("Save data cannot be null.");
        }
        Room room = new Room();
        if (snapshot.playerPosition() == null || snapshot.slimePosition() == null
                || !room.isWalkable(snapshot.playerPosition())
                || !room.isWalkable(snapshot.slimePosition())
                || snapshot.playerPosition().equals(snapshot.slimePosition())) {
            throw new IllegalArgumentException("Saved entity positions are invalid.");
        }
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

    private void move(int dx, int dy) {
        Position destination = new Position(player.position().x() + dx, player.position().y() + dy);
        if (!room.isWalkable(destination) || (slime.isAlive() && destination.equals(slime.position()))) {
            message = "That way is blocked.";
            return;
        }
        player.moveTo(destination);
        message = "Moved.";
    }

    private void interact() {
        if (potionAvailable && player.position().equals(POTION_POSITION)) {
            player.addPotion();
            potionAvailable = false;
            message = "Picked up a healing potion.";
        } else {
            message = "There is nothing to pick up here.";
        }
    }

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
