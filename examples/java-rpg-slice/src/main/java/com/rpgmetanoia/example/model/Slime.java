package com.rpgmetanoia.example.model;

/** The bouncy enemy the hero can try to defeat. */
public final class Slime {
    // The slime stays in one place in this small game.
    private final Position position;
    private final Health health;

    /** Makes a slime at a spot with some starting health. */
    public Slime(Position position, int currentHealth) {
        this.position = position;
        health = new Health(6, currentHealth);
    }

    /** Tells which spot the slime is on. */
    public Position position() {
        return position;
    }

    /** Tells how much health the slime has now. */
    public int health() {
        return health.current();
    }

    /** Says whether the slime still has health. */
    public boolean isAlive() {
        return health.isAlive();
    }

    /** Takes health away from the slime. */
    public void damage(int amount) {
        health.damage(amount);
    }
}
