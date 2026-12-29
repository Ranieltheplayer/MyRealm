package com.rpgmetanoia.example.model;

/** Counts the potions the hero is carrying. */
public final class Inventory {
    // Keep the number here so it can never be less than zero.
    private int potions;

    /** Starts the bag with the given number of potions. */
    public Inventory(int potions) {
        if (potions < 0) {
            throw new IllegalArgumentException("Potion count cannot be negative.");
        }
        this.potions = potions;
    }

    /** Tells how many potions are in the bag. */
    public int potions() {
        return potions;
    }

    /** Puts one more potion into the bag. */
    public void addPotion() {
        potions = Math.addExact(potions, 1);
    }

    /**
     * Takes one potion from the bag if there is one.
     *
     * @return true if a potion was taken, or false if the bag was empty
     */
    public boolean consumePotion() {
        if (potions == 0) {
            return false;
        }
        potions--;
        return true;
    }
}
