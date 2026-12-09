package com.rpgmetanoia.src.models.item.bag;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Epic;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class BagOfCollectables extends Item 
implements 
Epic,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public BagOfCollectables(int behaviorNum) {
        super(behaviorNum);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }

    public int getBehCount() { return getBehaviorCount(); }





}