package com.rpgmetanoia.src.common.models.submodels;

import com.rpgmetanoia.src.common.models.submodels.behavior.EnchantmentBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Enchantment {
    private final Identity identity = new Identity();
    private int behaviorCounter;
    private final EnchantmentBehavior[] behavior;

    public Enchantment() {
        this(0);
    }

    public Enchantment(int behaviorCapacity) {
        behavior = new EnchantmentBehavior[Math.max(0, behaviorCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setID(id);
        identity.setName(name);
    }

    public void generateID(int id, String name) {
        generateIdentity(id, name);
    }

    public Identity getIdentity() { return identity; }
    public int getBehaviorCount() { return behaviorCounter; }

    private void pushEnchantBehavior(EnchantmentBehavior enchantBehavior) {
        if (enchantBehavior == null || behaviorCounter >= behavior.length) return;
        behavior[behaviorCounter++] = enchantBehavior;
    }

    public void pushBehavior(EnchantmentBehavior enchantBehavior) {
        pushEnchantBehavior(enchantBehavior);
    }

    private EnchantmentBehavior returnEnchantBehavior(int slot) {
        if (slot < 0 || slot >= behaviorCounter) return null;
        return behavior[slot];
    }

    public EnchantmentBehavior returnBehavior(int behaviorSlot) {
        return returnEnchantBehavior(behaviorSlot);
    }

    private EnchantmentBehavior popAndReturnEnchantBehavior() {
        if (behaviorCounter <= 0) return null;
        EnchantmentBehavior temp = behavior[--behaviorCounter];
        behavior[behaviorCounter] = null;
        return temp;
    }

    public EnchantmentBehavior popAndReturnBehavior() {
        return popAndReturnEnchantBehavior();
    }

    private void popEnchantBehavior() {
        if (behaviorCounter <= 0) return;
        behavior[--behaviorCounter] = null;
    }

    public void popBehavior() {
        popEnchantBehavior();
    }
}
