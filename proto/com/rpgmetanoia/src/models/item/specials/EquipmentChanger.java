package com.rpgmetanoia.src.models.item.specials;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Unique;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class EquipmentChanger extends Item 
implements 
Unique,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public EquipmentChanger(int behaviorNum) {
        super(behaviorNum);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }

    public int getBehCount() { return getBehaviorCount(); }





}