package com.rpgmetanoia.src.models.item.collectables.legend;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.models.family.rarity.Legend;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class DashWithoutGeometry extends Item 
implements 
Legend,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public DashWithoutGeometry() {
        super(0);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
}