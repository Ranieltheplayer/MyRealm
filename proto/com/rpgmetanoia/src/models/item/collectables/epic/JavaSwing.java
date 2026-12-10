package com.rpgmetanoia.src.models.item.collectables.epic;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Epic;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class JavaSwing extends Item 
implements 
Epic,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public JavaSwing() {
        super(0);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
}