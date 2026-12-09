package com.rpgmetanoia.src.models.item.collectables.common;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Common;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class OldPatty extends Item 
implements 
Common,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public OldPatty() {
        super(0);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
}