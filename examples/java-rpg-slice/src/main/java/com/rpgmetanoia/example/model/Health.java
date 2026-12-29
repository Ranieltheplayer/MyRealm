package com.rpgmetanoia.example.model;

/** Keeps track of how much life a character has left. */
public final class Health {
    // Health can go down to zero, but never below it or above its maximum.
    private final int maximum;
    private int current;

    /** Gives a character its starting health. */
    public Health(int maximum, int current) {
        if (maximum <= 0 || current < 0 || current > maximum) {
            throw new IllegalArgumentException("Health must be between zero and a positive maximum.");
        }
        this.maximum = maximum;
        this.current = current;
    }

    /** Tells how much health is left right now. */
    public int current() {
        return current;
    }

    /** Tells the most health this character can have. */
    public int maximum() {
        return maximum;
    }

    /** Says whether the character still has any health. */
    public boolean isAlive() {
        return current > 0;
    }

    /** Takes away health, stopping at zero. */
    public void damage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Damage cannot be negative.");
        }
        current = Math.max(0, current - amount);
    }

    /** Gives back health, stopping at the character's maximum. */
    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Healing cannot be negative.");
        }
        current = Math.min(maximum, current + amount);
    }
}
