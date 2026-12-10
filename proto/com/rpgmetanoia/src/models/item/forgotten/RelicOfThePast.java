package com.rpgmetanoia.src.models.item.forgotten;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Uncommon;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class RelicOfThePast extends Item
implements 
Uncommon,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public RelicOfThePast(int behaviorNum) {
        super(behaviorNum);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }

    public int getBehCount() { return getBehaviorCount(); }





}