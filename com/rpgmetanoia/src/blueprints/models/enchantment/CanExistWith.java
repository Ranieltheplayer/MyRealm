package com.rpgmetanoia.src.blueprints.models.enchantment;

import com.rpgmetanoia.src.models.Identity;

public interface CanExistWith {
    Identity canExistWith();
    Identity canExistWith(Identity enchantFamilyGroupID);
    Identity canExistWith(Identity[] enchantFamilyGroupIDs);
}
