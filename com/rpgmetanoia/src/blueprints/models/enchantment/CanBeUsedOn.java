package com.rpgmetanoia.src.blueprints.models.enchantment;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeUsedOn {
    Identity canBeUsedOnObjectFamily();
    Identity[] canBeUsedOnObjectFamilies();
}
