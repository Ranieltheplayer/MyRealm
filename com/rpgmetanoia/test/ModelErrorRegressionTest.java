package com.rpgmetanoia.test;

import com.rpgmetanoia.src.common.models.Entity;
import com.rpgmetanoia.src.common.models.Level;
import com.rpgmetanoia.src.models.equip.armor.lower.boots.AtleastItWorks;

public final class ModelErrorRegressionTest {
    private ModelErrorRegressionTest() {}

    public static void main(String[] args) {
        entityLevelIsAccessible();
        experienceRemovalDoesNotOverflow();
        equipmentDurabilityIsInitialized();
    }

    private static void entityLevelIsAccessible() {
        Entity entity = new Entity();
        entity.getLevel().addExperience(7);
        check(entity.getLevel().getExperience() == 7, "Entity level should retain added experience.");
    }

    private static void experienceRemovalDoesNotOverflow() {
        Level level = new Level();
        level.setExperience(2);
        level.removeExperience(Integer.MAX_VALUE);
        check(level.getExperience() == 0, "Removing more than current experience should clamp to zero.");
    }

    private static void equipmentDurabilityIsInitialized() {
        AtleastItWorks boots = new AtleastItWorks(0, 0);
        check(boots.getDurability() == 10, "Constructor durability should be preserved.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
