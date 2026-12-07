package com.rpgmetanoia.src.models.item.collectables.omnipotence;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Omnipotence;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class CableOutOfNowhere extends Item 
implements 
Omnipotence,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public CableOutOfNowhere() {
        super(0);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
}