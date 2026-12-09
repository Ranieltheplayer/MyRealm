package com.rpgmetanoia.src.models.equip.amulet.specials;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.Enchantment;
import com.rpgmetanoia.src.behavior.types.EquipmentBehavior;
import com.rpgmetanoia.src.blueprints.models.equipment.*;
import com.rpgmetanoia.src.models.equip.amulet.AmuletEquipment;

public class DevelopersFavorite extends AmuletEquipment 
implements 
Amulet,
Special
{

    public DevelopersFavorite(int enchantmentCapacity, int behaviorCapacity) {
        super(enchantmentCapacity, behaviorCapacity, 1);
    }

    @Override
    public int getAmuletValue() {
        return 5000 + getEnhanceAmount();
    }
    @Override
    public int[] getSpecialValues() {
        int[] values = new int[3];
        values[0] = 5000;
        values[1] = 1000;
        values[2] = 1000;
        return values;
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