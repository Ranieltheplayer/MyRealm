package com.rpgmetanoia.src.blueprints.models.entity;

public interface CanAttack {
    int getAttack();

    default int attack() {
        return getAttack();
    }
}