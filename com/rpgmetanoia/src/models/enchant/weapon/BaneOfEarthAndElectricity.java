package com.rpgmetanoia.src.models.enchant.weapon;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.blueprints.models.enchantment.*;
import com.rpgmetanoia.src.common.models.submodels.Enchantment;
import com.rpgmetanoia.src.common.models.submodels.behavior.EnchantmentBehavior;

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

    public void genID(int id, String name) {
        generateID(id, name);
    }
    public Identity getID() {
        return getIdentity();
    }

    public int getBehCount() {
        return getBehaviorCount();
    }

    public void pushBeh(EnchantmentBehavior behavior) {
        pushBehavior(behavior);
    }
    public EnchantmentBehavior returnBeh(int slot) {
        return returnBehavior(slot);
    }
    public EnchantmentBehavior popAndReturnBeh() {
        return popAndReturnBehavior();
    }
    public void popBeh() {
        popBehavior();
    }
}