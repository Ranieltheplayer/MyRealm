package com.rpgmetanoia.src.models.item.collectables.basic;

import com.rpgmetanoia.src.models.family.rarity.Basic;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class JarFilledOfNothing extends Item 
implements 
Basic,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public JarFilledOfNothing() {
        super(0);
    }

    public void genID(int id, int name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}