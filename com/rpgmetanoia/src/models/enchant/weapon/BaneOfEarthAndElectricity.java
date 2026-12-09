package com.rpgmetanoia.src.models.enchant.weapon;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.blueprints.models.enchantment.*;
import com.rpgmetanoia.src.common.models.submodels.Enchantment;
import com.rpgmetanoia.src.behavior.types.EnchantmentBehavior;

public class BaneOfEarthAndElectricity extends Enchantment
implements 
CanBeUsedOn,
CanExistWith,
Obtainable,
Permanent
{
    public BaneOfEarthAndElectricity(int behaviorCapacity) {
        super(behaviorCapacity);
    }

    public void genId(int id, String name) {
        generateId(id, name);
    }
    public Identity getId() {
        return getIdentity();
    }

    public int getBehCount() {
        return getBehaviorCount();
    }

    public void pushBehavior(EnchantmentBehavior behavior) {
        super.pushBehavior(behavior);
    }
    public EnchantmentBehavior returnBehavior(int slot) {
        return super.returnBehavior(slot);
    }
    public EnchantmentBehavior popAndReturnBehavior() {
        return super.popAndReturnBehavior();
    }
    public void popBehavior() {
        super.popBehavior();
    }
}