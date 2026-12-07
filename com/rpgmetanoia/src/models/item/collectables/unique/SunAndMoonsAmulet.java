package com.rpgmetanoia.src.models.item.collectables.unique;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Unique;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class SunAndMoonsAmulet extends Item 
implements 
Unique,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public SunAndMoonsAmulet() {
        super(0);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}