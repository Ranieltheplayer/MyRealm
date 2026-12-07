package com.rpgmetanoia.src.models.item.collectables.common;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Common;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class StatuteOfFire extends Item 
implements 
Common,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public StatuteOfFire() {
        super(0);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}