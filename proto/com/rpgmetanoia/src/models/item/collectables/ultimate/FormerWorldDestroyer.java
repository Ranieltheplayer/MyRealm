package com.rpgmetanoia.src.models.item.collectables.ultimate;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Ultimate;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class FormerWorldDestroyer extends Item 
implements 
Ultimate,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public FormerWorldDestroyer() {
        super(0);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
}