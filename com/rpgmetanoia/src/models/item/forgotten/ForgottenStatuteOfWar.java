package com.rpgmetanoia.src.models.item.forgotten;

import com.rpgmetanoia.src.models.family.rarity.Legend;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class ForgottenStatuteOfWar extends Item 
implements 
Legend,
Consumable,
Craftable,
Discardable,
Insertable,
Obtainable
{
    public ForgottenStatutteOfWar(int behaviorNum) {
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