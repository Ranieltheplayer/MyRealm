package com.rpgmetanoia.src.models.item.collectables.epic;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Epic;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class IcyJar extends Item 
implements 
Epic,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public IcyJar() {
        super(0);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}