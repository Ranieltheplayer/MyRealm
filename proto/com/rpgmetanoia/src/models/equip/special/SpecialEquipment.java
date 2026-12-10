package com.rpgmetanoia.src.models.equip.special;

import com.rpgmetanoia.src.blueprints.models.equipment.Breakable;
import com.rpgmetanoia.src.blueprints.models.equipment.CanBeEnhanced;
import com.rpgmetanoia.src.blueprints.models.equipment.Enchantable;
import com.rpgmetanoia.src.blueprints.models.equipment.Fixable;
import com.rpgmetanoia.src.blueprints.models.equipment.Obtainable;
import com.rpgmetanoia.src.common.models.Equipment;
import com.rpgmetanoia.src.common.models.submodels.Enchantment;

public abstract class SpecialEquipment extends Equipment
        implements CanBeEnhanced, Enchantable, Breakable, Fixable, Obtainable {

    protected SpecialEquipment() {
        super();
    }

    protected SpecialEquipment(int enchantmentCapacity, int behaviorCapacity) {
        super(enchantmentCapacity, behaviorCapacity);
    }

    protected SpecialEquipment(int enchantmentCapacity, int behaviorCapacity, int durability) {
        super(enchantmentCapacity, behaviorCapacity, durability);
    }

    @Override
    public void enhance(int amount) {
        addEnhanceAmount(amount);
    }

    @Override
    public void enchant(Enchantment enchant) {
        pushEnchant(enchant);
    }

    @Override
    public Enchantment getRecentEnchant() {
        return returnEnchant(getEnchantmentCount() - 1);
    }

    @Override
    public Enchantment getEnchant(int enchantSlot) {
        return returnEnchant(enchantSlot);
    }

    @Override
    public Enchantment[] getEnchants() {
        Enchantment[] result = new Enchantment[getEnchantmentCount()];
        for (int i = 0; i < result.length; i++) {
            result[i] = returnEnchant(i);
        }
        return result;
    }

    @Override
    public void breakEquipment(Runnable breakMethod) {
        if (breakMethod != null) {
            breakMethod.run();
        }
    }

    @Override
    public void fixEquipment(Runnable fixMethod) {
        if (fixMethod != null) {
            fixMethod.run();
        }
    }

    @Override
    public Equipment obtain() {
        return this;
    }

    @Override
    public Equipment obtain(Runnable obtainMethod) {
        if (obtainMethod != null) {
            obtainMethod.run();
        }
        return this;
    }
}