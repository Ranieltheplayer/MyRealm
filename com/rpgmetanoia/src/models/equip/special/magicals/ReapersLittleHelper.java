package com.rpgmetanoia.src.models.equip.special.special;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.Enchantment;
import com.rpgmetanoia.src.common.models.submodels.behavior.EquipmentBehavior;
import com.rpgmetanoia.src.blueprints.models.equipment.*;
import com.rpgmetanoia.src.models.equip.special.SpecialEquipment;
import com.rpgmetanoia.src.models.family.equipment.*;

public class ReapersLittleHelper extends SpecialEquipment 
implements 
Special
{

    public ReapersLittleHelper(int enchantmentCapacity, int behaviorCapacity) {
        super(enchantmentCapacity, behaviorCapacity);
        setDurability(1);
    }

    @Override
    public int[] getSpecialValues() {
        int[] value = new int[3];

        value[0] = 100 + getEnhanceAmount();
        value[1] = 100 + getEnhanceAmount();
        value[2] = 1000 + getEnhanceAmount();
        return value;
    }

    public void pushEnc(Enchantment enchant) { pushEnchant(enchant); }
    public void pushBeh(EquipmentBehavior behavior) { pushBehavior(behavior); }
    public int getEnchantCount() { return getEnchantmentCount(); }
    public int getBehCount() { return getBehaviorCount(); }
    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
    public int getDura() { return getDurability(); }
    public int getEnhAmount() { return getEnhanceAmount(); }
    public void setEnhAmount(int newAmount) { setEnhanceAmount(newAmount); }
    public void addEnhAmount(int adder) { addEnhanceAmount(adder); }

    public Enchantment returnEnc(int slot) { return returnEnchant(slot); }
    public EquipmentBehavior returnBeh(int slot) { return returnBehavior(slot); }

    public Enchantment popAndReturnEnc() { return popAndReturnEnchant(); }
    public EquipmentBehavior popAndReturnBeh() { return popAndReturnBehavior(); }

    public void popEnc() { popEnchant(); }
    public void popBeh() { popBehavior(); }
}