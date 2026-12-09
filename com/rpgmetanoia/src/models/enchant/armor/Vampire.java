package com.rpgmetanoia.src.models.enchant.armor;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.blueprints.models.enchantment.*;
import com.rpgmetanoia.src.common.models.submodels.Enchantment;

public class Vampire extends Enchantment
implements 
CanBeUsedOn,
CanExistWith,
Obtainable,
Permanent
{
    public Vampire(int behaviorCapacity) {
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





}