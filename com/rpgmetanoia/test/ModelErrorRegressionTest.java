package com.rpgmetanoia.test;

import com.rpgmetanoia.src.behavior.types.EntityBehavior;
import com.rpgmetanoia.src.behavior.types.EnchantmentBehavior;
import com.rpgmetanoia.src.behavior.types.EquipmentBehavior;
import com.rpgmetanoia.src.behavior.types.EnvironmentBehavior;
import com.rpgmetanoia.src.behavior.types.ItemBehavior;
import com.rpgmetanoia.src.behavior.types.MaterialBehavior;
import com.rpgmetanoia.src.behavior.types.SkillBehavior;
import com.rpgmetanoia.src.behavior.types.StabilityBehavior;
import com.rpgmetanoia.src.behavior.types.WeatherBehavior;
import com.rpgmetanoia.src.blueprints.models.entity.CanAttack;
import com.rpgmetanoia.src.common.models.Entity;
import com.rpgmetanoia.src.common.models.Level;
import com.rpgmetanoia.src.common.models.submodels.Family;
import com.rpgmetanoia.src.models.equip.armor.lower.boots.AtleastItWorks;
import com.rpgmetanoia.src.models.equip.special.pets.Dog;
import com.rpgmetanoia.src.models.enchant.weapon.Flash;
import com.rpgmetanoia.src.models.entity.npc.earth.vulcaenaec.fount.Delime;
import com.rpgmetanoia.src.models.entity.npc.earth.newfor.asper.Bandittos;
import com.rpgmetanoia.src.models.gamecurrency.Gold;
import com.rpgmetanoia.src.models.item.foods.Egg;
import com.rpgmetanoia.src.models.location.envi.Plain;
import com.rpgmetanoia.src.models.location.stabi.Normal;
import com.rpgmetanoia.src.models.location.weath.Sunny;
import com.rpgmetanoia.src.models.mat.ores.IronOre;
import com.rpgmetanoia.src.models.skill.offense.Fireball;

public final class ModelErrorRegressionTest {
    private ModelErrorRegressionTest() {}

    public static void main(String[] args) {
        entityLevelIsAccessible();
        experienceRemovalDoesNotOverflow();
        equipmentDurabilityIsInitialized();
        entityAttackUsesAttackStat();
        entityDamagePreservesExistingInputSemantics();
        behaviorForwardersPreserveStorageBehavior();
        equipmentBehaviorApiIsInherited();
        categoryBehaviorApisAreInherited();
        currencyCompatibilityApiIsInherited();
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

    private static void entityAttackUsesAttackStat() {
        CanAttack entity = new Bandittos(10, 2, 17, 1, 3, 4, 5, 6, 7, 8);
        check(entity.attack() == 17, "Attack should return the entity attack stat.");
        check(entity.getAttack() == 17, "Attack capability should expose its attack stat.");
    }

    private static void entityDamagePreservesExistingInputSemantics() {
        Bandittos clampedEntity = new Bandittos(10, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        clampedEntity.getDamaged(-3);
        check(clampedEntity.getHp() == 10, "Negative damage should remain clamped for this entity.");
        clampedEntity.getDamaged(4);
        check(clampedEntity.getHp() == 6, "Positive damage should reduce HP.");

        Delime rawDamageEntity = new Delime(10, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        rawDamageEntity.getDamaged(-3);
        check(rawDamageEntity.getHp() == 13, "Negative damage should retain raw behavior for this entity.");
        rawDamageEntity.getDamaged(4);
        check(rawDamageEntity.getHp() == 9, "Positive raw damage should reduce HP.");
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

    private static void equipmentBehaviorApiIsInherited() {
        Dog equipment = new Dog(0, 1);
        EquipmentBehavior behavior = new EquipmentBehavior();
        equipment.pushBehavior(behavior);
        check(equipment.getBehaviorCount() == 1, "Equipment behavior should be stored.");
        check(equipment.returnBehavior(0) == behavior, "Equipment behavior should be returned.");
        check(equipment.popAndReturnBehavior() == behavior, "Equipment behavior should be popped.");
        check(equipment.getBehaviorCount() == 0, "Popped equipment behavior should be removed.");
    }

    private static void categoryBehaviorApisAreInherited() {
        Egg item = new Egg(1);
        ItemBehavior itemBehavior = new ItemBehavior();
        item.pushBehavior(itemBehavior);
        check(item.returnBehavior(0) == itemBehavior, "Item behavior should be inherited.");
        check(item.popAndReturnBehavior() == itemBehavior, "Item behavior should pop.");

        IronOre material = new IronOre(1);
        MaterialBehavior materialBehavior = new MaterialBehavior();
        material.pushBehavior(materialBehavior);
        check(material.returnBehavior(0) == materialBehavior, "Material behavior should be inherited.");
        check(material.popAndReturnBehavior() == materialBehavior, "Material behavior should pop.");

        Fireball skill = new Fireball(1);
        SkillBehavior skillBehavior = new SkillBehavior();
        skill.pushBehavior(skillBehavior);
        check(skill.returnBehavior(0) == skillBehavior, "Skill behavior should be inherited.");
        check(skill.popAndReturnBehavior() == skillBehavior, "Skill behavior should pop.");

        Flash enchantment = new Flash(1);
        EnchantmentBehavior enchantmentBehavior = new EnchantmentBehavior();
        enchantment.pushBehavior(enchantmentBehavior);
        check(enchantment.returnBehavior(0) == enchantmentBehavior,
                "Enchantment behavior should be inherited.");
        check(enchantment.popAndReturnBehavior() == enchantmentBehavior,
                "Enchantment behavior should pop.");

        Plain environment = new Plain(1);
        EnvironmentBehavior environmentBehavior = new EnvironmentBehavior();
        environment.pushBehavior(environmentBehavior);
        check(environment.returnBehavior(0) == environmentBehavior,
                "Environment behavior should be inherited.");
        check(environment.popAndReturnBehavior() == environmentBehavior,
                "Environment behavior should pop.");

        Normal stability = new Normal(1);
        StabilityBehavior stabilityBehavior = new StabilityBehavior();
        stability.pushBehavior(stabilityBehavior);
        check(stability.returnBehavior(0) == stabilityBehavior,
                "Stability behavior should be inherited.");
        check(stability.popAndReturnBehavior() == stabilityBehavior,
                "Stability behavior should pop.");

        Sunny weather = new Sunny(1);
        WeatherBehavior weatherBehavior = new WeatherBehavior();
        weather.pushBehavior(weatherBehavior);
        check(weather.returnBehavior(0) == weatherBehavior, "Weather behavior should be inherited.");
        check(weather.popAndReturnBehavior() == weatherBehavior, "Weather behavior should pop.");
    }

    private static void currencyCompatibilityApiIsInherited() {
        Gold currency = new Gold();
        Gold comparisonCurrency = new Gold();
        currency.genId(1, "gold");
        check(currency.getId() == currency.getIdentity(), "Currency identity alias should be inherited.");
        check(currency.getId().getNumeralId() == 1 && "gold".equals(currency.getId().getIdName()),
                "Currency identity alias should retain generated values.");

        currency.setEquivalence(2);
        comparisonCurrency.setEquivalence(4);
        check(currency.getEquivalence() == 2, "Currency equivalence alias should be inherited.");
        check(currency.getRatioTo(comparisonCurrency) == 0.5,
                "Currency ratio alias should delegate to the shared calculation.");

        currency.setTotalMaxAmount(10);
        currency.occupyAmount(3);
        check(currency.getOccupiedAmount() == 3, "Currency amount aliases should share state.");
        check(currency.getAvailableAmount() == 7, "Available amount alias should share state.");
        currency.modifyEquivalence(1);
        currency.modifyTotalMaxAmount(2);
        currency.releaseAmount(1);
        check(currency.getEquivalence() == 3, "Currency equivalence modifier alias should delegate.");
        check(currency.getTotalMaxAmount() == 12, "Currency maximum modifier alias should delegate.");
        check(currency.getOccupiedAmount() == 2, "Currency release alias should update shared state.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
