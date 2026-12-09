package com.rpgmetanoia.src.models.item.orbs;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.behavior.types.ItemBehavior;
import com.rpgmetanoia.src.models.family.rarity.Rare;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class NormalOrb extends Item 
implements 
Rare,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public NormalOrb(int behaviorNum) {
        super(behaviorNum);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }

    public int getBehCount() { return getBehaviorCount(); }

    public void pushBehavior(ItemBehavior itemBehavior) {
        super.pushBehavior(itemBehavior);
    }
    public ItemBehavior returnBehavior(int slot) {
        return super.returnBehavior(slot);
    }
    public ItemBehavior popAndReturnBehavior() {
        return super.popAndReturnBehavior();
    }
    public void popBehavior() {
        super.popBehavior();
    }
}