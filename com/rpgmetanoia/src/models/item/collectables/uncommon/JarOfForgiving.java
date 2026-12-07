package com.rpgmetanoia.src.models.item.collectables.uncommon;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Uncommon;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class JarOfForgiving extends Item 
implements 
Uncommon,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public JarOfForgiving() {
        super(0);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}