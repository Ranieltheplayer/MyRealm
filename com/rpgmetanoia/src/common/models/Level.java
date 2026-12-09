package com.rpgmetanoia.src.common.models;

import java.io.Serializable;

public class Level implements Serializable {
    private static final long serialVersionUID = 1L;

    private int exp;

    public Level() {
        this.exp = 0;
    }

    public int getExperience() { return exp; }

    public void setExperience(int newExp) {
        if (newExp < 0) throw new IllegalArgumentException("Experience cannot be negative.");
        exp = newExp;
    }

    public void modifyExperience(int modifier) {
        addExperience(modifier);
    }

    public void addExperience(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Experience amount cannot be negative.");
        exp = Math.addExact(exp, amount);
    }

    public void removeExperience(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Experience amount cannot be negative.");
        exp = amount >= exp ? 0 : exp - amount;
    }
}
