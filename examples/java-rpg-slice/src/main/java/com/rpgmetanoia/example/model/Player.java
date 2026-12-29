package com.rpgmetanoia.example.model;

/** The hero the player moves around the room. */
public final class Player {
    // The hero's spot may change while playing.
    private Position position;
    // Health and potions each have their own small helper.
    private final Health health;
    private final Inventory inventory;

    /** Makes a hero at a spot with some health and potions. */
    public Player(Position position, int currentHealth, int potions) {
        this.position = position;
        health = new Health(10, currentHealth);
        inventory = new Inventory(potions);
    }

    /** Tells which spot the hero is standing on. */
    public Position position() {
        return position;
    }

    /** Tells how much health the hero has now. */
    public int health() {
        return health.current();
    }

    /** Tells the most health the hero can have. */
    public int maximumHealth() {
        return health.maximum();
    }

    /** Says whether the hero still has health. */
    public boolean isAlive() {
        return health.isAlive();
    }

    /** Tells how many potions the hero is carrying. */
    public int potions() {
        return inventory.potions();
    }

    /** Puts the hero on a new spot. */
    public void moveTo(Position newPosition) {
        position = newPosition;
    }

    /** Takes health away from the hero. */
    public void damage(int amount) {
        health.damage(amount);
    }

    /** Gives health back to the hero. */
    public void heal(int amount) {
        health.heal(amount);
    }

    /** Tries to take one potion from the hero's bag. */
    public boolean consumePotion() {
        return inventory.consumePotion();
    }

    /** Puts one potion into the hero's bag. */
    public void addPotion() {
        inventory.addPotion();
    }
}
