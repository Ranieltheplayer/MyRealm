package com.rpgmetanoia.test;

import com.rpgmetanoia.src.behavior.types.EntityBehavior;
import com.rpgmetanoia.src.common.models.Entity;
import com.rpgmetanoia.src.common.models.Level;
import com.rpgmetanoia.src.common.models.submodels.Family;
import com.rpgmetanoia.src.models.equip.armor.lower.boots.AtleastItWorks;
import com.rpgmetanoia.src.models.entity.npc.earth.newfor.asper.Bandittos;

public final class ModelErrorRegressionTest {
    private ModelErrorRegressionTest() {}

    public static void main(String[] args) {
        entityLevelIsAccessible();
        experienceRemovalDoesNotOverflow();
        equipmentDurabilityIsInitialized();
        behaviorForwardersPreserveStorageBehavior();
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

    private static void behaviorForwardersPreserveStorageBehavior() {
        Bandittos entity = new Bandittos(0, 1);
        EntityBehavior behavior = new EntityBehavior();
        entity.pushBehavior(behavior);
        check(entity.getBehaviorCount() == 1, "Behavior should be stored.");
        check(entity.returnBehavior(0) == behavior, "Stored behavior should be returned.");
        check(entity.popAndReturnBehavior() == behavior, "Popped behavior should be returned.");
        check(entity.getBehaviorCount() == 0, "Popped behavior should be removed.");

        Family family = new Family(1);
        family.pushBehavior(behavior);
        entity.setFamily(family);
        entity.pushFamilialBehavior();
        check(entity.getBehaviorCount() == 1, "Family behaviors should be copied.");
        entity.popBehavior();
        check(entity.getBehaviorCount() == 0, "Behavior should be removed.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
