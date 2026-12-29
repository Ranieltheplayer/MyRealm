package com.rpgmetanoia.example.model;

public final class Health {
    private final int maximum;
    private int current;

    public Health(int maximum, int current) {
        if (maximum <= 0 || current < 0 || current > maximum) {
            throw new IllegalArgumentException("Health must be between zero and a positive maximum.");
        }
        this.maximum = maximum;
        this.current = current;
    }

    public int current() {
        return current;
    }

    public int maximum() {
        return maximum;
    }

    public boolean isAlive() {
        return current > 0;
    }

    public void damage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Damage cannot be negative.");
        }
        current = Math.max(0, current - amount);
    }

    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Healing cannot be negative.");
        }
        current = Math.min(maximum, current + amount);
    }
}
