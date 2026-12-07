package com.rpgmetanoia.src.models.item.keys;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Basic;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class ShatteredKey extends Item 
implements 
Basic,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public ShatteredKey() {
        super(0);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}