package com.rpgmetanoia.src.models.item.miscellaneous;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Omnipotence;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class CustomAnimatedBackground extends Item 
implements 
Omnipotence,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public CustomAnimatedBackground() {
        super(0);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
}