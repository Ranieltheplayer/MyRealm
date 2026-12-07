package com.rpgmetanoia.src.models.item.keys;

import com.rpgmetanoia.src.models.family.rarity.Omnipotence;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class BagOfShiningDiamonds extends Item 
implements 
Omnipotence,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public BagOfShiningDiamonds(int behaviorNum) {
        super(behaviorNum);
    }

    public void genID(int id, int name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }

    public int getBehCount() { return getBehaviorCount(); }

    public void pushBeh(ItemBehavior itemBehavior) {
        pushBehavior(itemBehavior);
    }
    public ItemBehavior returnBeh(int slot) {
        returnBehavior(slot);
    }
    public ItemBehavior popAndReturnBeh() {
        popAndReturnBehavior()
    }
    public void popBeh() {
        popBehavior();
    }
}