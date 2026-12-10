package com.rpgmetanoia.src.models.item.collectables.unique;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Unique;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class SynnsMicrowave extends Item 
implements 
Unique,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public SynnsMicrowave() {
        super(0);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
}