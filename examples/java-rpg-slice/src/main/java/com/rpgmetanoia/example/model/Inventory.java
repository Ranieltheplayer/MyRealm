package com.rpgmetanoia.example.model;

public final class Inventory {
    private int potions;

    public Inventory(int potions) {
        if (potions < 0) {
            throw new IllegalArgumentException("Potion count cannot be negative.");
        }
        this.potions = potions;
    }

    public int potions() {
        return potions;
    }

    public void addPotion() {
        potions = Math.addExact(potions, 1);
    }

    public boolean consumePotion() {
        if (potions == 0) {
            return false;
        }
        potions--;
        return true;
    }
}
