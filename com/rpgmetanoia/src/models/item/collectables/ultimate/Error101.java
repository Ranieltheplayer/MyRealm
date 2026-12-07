package com.rpgmetanoia.src.models.item.collectables.ultimate;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Ultimate;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class Error101 extends Item 
implements 
Ultimate,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public Error101() {
        super(0);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}