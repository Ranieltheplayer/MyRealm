package com.rpgmetanoia.src.models.item.orbs;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Ultimate;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class VoidalOrb extends Item 
implements 
Ultimate,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public VoidalOrb(int behaviorNum) {
        super(behaviorNum);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }

    public int getBehCount() { return getBehaviorCount(); }





}