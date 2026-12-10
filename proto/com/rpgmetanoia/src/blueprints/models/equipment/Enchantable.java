package com.rpgmetanoia.src.blueprints.models.equipment;

import com.rpgmetanoia.src.common.models.submodels.Enchantment;

public interface Enchantable {
    void enchant(Enchantment enchant);
    Enchantment getRecentEnchant();
    Enchantment getEnchant(int enchantSlot);
    Enchantment[] getEnchants();
}
