package com.rpgmetanoia.src.models.item.collectables.legend;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Legend;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class NoWheeledCart extends Item 
implements 
Legend,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public NoWheeledCart() {
        super(0);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}