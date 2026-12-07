package com.rpgmetanoia.src.blueprints.models.enchantment;

public interface Permanent {
    boolean isPermanent();
    boolean canBecomeTemporary();
    boolean canBecomeTimed();
}
