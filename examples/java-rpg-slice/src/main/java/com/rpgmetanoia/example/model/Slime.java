package com.rpgmetanoia.example.model;

public final class Slime {
    private final Position position;
    private final Health health;

    public Slime(Position position, int currentHealth) {
        this.position = position;
        health = new Health(6, currentHealth);
    }

    public Position position() {
        return position;
    }

    public int health() {
        return health.current();
    }

    public boolean isAlive() {
        return health.isAlive();
    }

    public void damage(int amount) {
        health.damage(amount);
    }
}
