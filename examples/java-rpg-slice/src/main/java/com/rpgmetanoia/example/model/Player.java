package com.rpgmetanoia.example.model;

public final class Player {
    private Position position;
    private final Health health;
    private final Inventory inventory;

    public Player(Position position, int currentHealth, int potions) {
        this.position = position;
        health = new Health(10, currentHealth);
        inventory = new Inventory(potions);
    }

    public Position position() {
        return position;
    }

    public int health() {
        return health.current();
    }

    public int maximumHealth() {
        return health.maximum();
    }

    public boolean isAlive() {
        return health.isAlive();
    }

    public int potions() {
        return inventory.potions();
    }

    public void moveTo(Position newPosition) {
        position = newPosition;
    }

    public void damage(int amount) {
        health.damage(amount);
    }

    public void heal(int amount) {
        health.heal(amount);
    }

    public boolean consumePotion() {
        return inventory.consumePotion();
    }

    public void addPotion() {
        inventory.addPotion();
    }
}
