package com.rpgmetanoia.src.models.equip.special.magicals;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.Enchantment;
import com.rpgmetanoia.src.behavior.types.EquipmentBehavior;
import com.rpgmetanoia.src.blueprints.models.equipment.*;
import com.rpgmetanoia.src.models.equip.special.SpecialEquipment;

public class ReapersLittleHelper extends SpecialEquipment 
implements 
Special
{

    public ReapersLittleHelper(int enchantmentCapacity, int behaviorCapacity) {
        super(enchantmentCapacity, behaviorCapacity, 1);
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
    public void pushBehavior(EquipmentBehavior behavior) { super.pushBehavior(behavior); }
    public int getEnchantCount() { return getEnchantmentCount(); }
    public int getBehCount() { return getBehaviorCount(); }
    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
    public int getDura() { return getDurability(); }
    public int getEnhAmount() { return getEnhanceAmount(); }
    public void setEnhAmount(int newAmount) { setEnhanceAmount(newAmount); }
    public void addEnhAmount(int adder) { addEnhanceAmount(adder); }

    public Enchantment returnEnc(int slot) { return returnEnchant(slot); }
    public EquipmentBehavior returnBehavior(int slot) { return super.returnBehavior(slot); }

    public Enchantment popAndReturnEnc() { return popAndReturnEnchant(); }
    public EquipmentBehavior popAndReturnBehavior() { return super.popAndReturnBehavior(); }

    public void popEnc() { popEnchant(); }
    public void popBehavior() { super.popBehavior(); }
}