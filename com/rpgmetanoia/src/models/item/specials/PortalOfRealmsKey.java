package com.rpgmetanoia.src.models.item.specials;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.behavior.ItemBehavior;
import com.rpgmetanoia.src.models.family.rarity.Omnipotence;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class PortalOfRealmsKey extends Item 
implements 
Omnipotence,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public PortalOfRealmsKey(int behaviorNum) {
        super(behaviorNum);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }

    public int getBehCount() { return getBehaviorCount(); }

    public void pushBeh(ItemBehavior itemBehavior) {
        pushBehavior(itemBehavior);
    }
    public ItemBehavior returnBeh(int slot) {
        return returnBehavior(slot);
    }
    public ItemBehavior popAndReturnBeh() {
        return popAndReturnBehavior();
    }
    public void popBeh() {
        popBehavior();
    }
}