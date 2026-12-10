package com.rpgmetanoia.src.models.item.collectables.rare;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Rare;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class SomethingThatExists extends Item 
implements 
Rare,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public SomethingThatExists() {
        super(0);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
}