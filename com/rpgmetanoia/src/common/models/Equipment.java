package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.common.models.submodels.Enchantment;
import com.rpgmetanoia.src.behavior.types.EquipmentBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Equipment {
    private final Identity identity = new Identity();
    private int enhanceAmount;
    private int durability;
    private int enchantCounter;
    private int behaviorCounter;
    private final Enchantment[] enchantments;
    private final EquipmentBehavior[] behavior;

    public Equipment() {
        this(0, 0);
    }

    public Equipment(int enchantmentCapacity, int behaviorCapacity) {
        this(enchantmentCapacity, behaviorCapacity, 0);
    }

    public Equipment(int enchantmentCapacity, int behaviorCapacity, int durability) {
        enchantments = new Enchantment[Math.max(0, enchantmentCapacity)];
        behavior = new EquipmentBehavior[Math.max(0, behaviorCapacity)];
        this.durability = Math.max(0, durability);
    }

    private void generateIdentity(int id, String name) {
        identity.setID(id);
        identity.setName(name);
    }

    public void generateID(int id, String name) {
        generateIdentity(id, name);
    }

    private void pushEnchantment(Enchantment enchant) {
        if (enchant != null && enchantCounter < enchantments.length) {
            enchantments[enchantCounter++] = enchant;
        }
    }

    private void pushEquipBehavior(EquipmentBehavior equipBehavior) {
        if (equipBehavior != null && behaviorCounter < behavior.length) {
            behavior[behaviorCounter++] = equipBehavior;
        }
    }

    public void pushEnchant(Enchantment enchant) { pushEnchantment(enchant); }
    public void pushBehavior(EquipmentBehavior behavior) { pushEquipBehavior(behavior); }
    public int getEnchantmentCount() { return enchantCounter; }
    public int getBehaviorCount() { return behaviorCounter; }
    public Identity getIdentity() { return identity; }
    public int getDurability() { return durability; }
    public int getEnhanceAmount() { return enhanceAmount; }
    public void setDurability(int durability) { this.durability = Math.max(0, durability); }
    public void setEnhanceAmount(int newAmount) { this.enhanceAmount = Math.max(0, newAmount); }
    public void addEnhanceAmount(int adder) {
        this.enhanceAmount = Math.max(0, Math.addExact(this.enhanceAmount, adder));
    }

    private Enchantment returnEnchantment(int slot) {
        if (slot < 0 || slot >= enchantCounter) return null;
        return enchantments[slot];
    }

    private EquipmentBehavior returnEquipBehavior(int slot) {
        if (slot < 0 || slot >= behaviorCounter) return null;
        return behavior[slot];
    }

    public Enchantment returnEnchant(int slot) { return returnEnchantment(slot); }
    public EquipmentBehavior returnBehavior(int slot) { return returnEquipBehavior(slot); }

    private Enchantment popAndReturnEnchantment() {
        if (enchantCounter <= 0) return null;
        Enchantment temp = enchantments[--enchantCounter];
        enchantments[enchantCounter] = null;
        return temp;
    }

    private EquipmentBehavior popAndReturnEquipBehavior() {
        if (behaviorCounter <= 0) return null;
        EquipmentBehavior temp = behavior[--behaviorCounter];
        behavior[behaviorCounter] = null;
        return temp;
    }

    public Enchantment popAndReturnEnchant() { return popAndReturnEnchantment(); }
    public EquipmentBehavior popAndReturnBehavior() { return popAndReturnEquipBehavior(); }

    private void popEnchantment() {
        if (enchantCounter > 0) enchantments[--enchantCounter] = null;
    }

    private void popEquipBehavior() {
        if (behaviorCounter > 0) behavior[--behaviorCounter] = null;
    }

    public void popEnchant() { popEnchantment(); }
    public void popBehavior() { popEquipBehavior(); }
}
