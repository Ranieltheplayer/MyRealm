package com.rpgmetanoia.src.models.enchant.others;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.blueprints.models.enchantment.*;
import com.rpgmetanoia.src.common.models.submodels.Enchantment;

public class EarthAndShock extends Enchantment
implements 
CanBeUsedOn,
CanExistWith,
Obtainable,
Permanent
{
    public EarthAndShock(int behaviorCapacity) {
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