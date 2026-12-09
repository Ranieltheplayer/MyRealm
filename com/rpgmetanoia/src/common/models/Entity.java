package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.behavior.types.EntityBehavior;
import com.rpgmetanoia.src.models.Identity;

import com.rpgmetanoia.src.common.models.submodels.Family;

public class Entity {
    private final Identity identity = new Identity();
    private final Level levels = new Level();
    private Family entityFamily;
    
    private int hp;
    private int def;
    private int atk;
    private int atkSpd;
    private int spd;
    private int iq;
    private int eq;
    private int flexibility;
    private int agility;
    private int coordination;

    private int equipCounter;
    private int invCounter;
    private int itemCounter;
    private int skillCounter;
    private int behaviorCounter;

    private final Equipment[] equipSlot;
    private final Item[] inventory;
    private final Material[] itemSlot;
    private final Skill[] skillSlot;
    private final EntityBehavior[] behavior;

    public Entity() {
        this(0, 0, 0, 0, 0);
    }

    public Entity(int equipmentSlots, int inventorySlots, int itemSlots,
                  int skillSlots, int behaviorSlots) {
        this(equipmentSlots, inventorySlots, itemSlots, skillSlots, behaviorSlots, new Family());
    }

    protected Entity(int equipmentSlots, int inventorySlots, int itemSlots,
                     int skillSlots, int behaviorSlots, Family family) {
        entityFamily = family == null ? new Family() : family;
        this.equipCounter = 0;
        this.invCounter = 0;
        this.itemCounter = 0;
        this.skillCounter = 0;
        this.behaviorCounter = 0;

        equipSlot = new Equipment[Math.max(0, equipmentSlots)];
        inventory = new Item[Math.max(0, inventorySlots)];
        itemSlot = new Material[Math.max(0, itemSlots)];
        skillSlot = new Skill[Math.max(0, skillSlots)];
        behavior = new EntityBehavior[Math.max(0, behaviorSlots)];
    }

    public Entity(int hp, int defense, int attack, int attackSpeed, int speed,
                  int iq, int eq, int flexibility, int agility, int coordination) {
        this(hp, defense, attack, attackSpeed, speed, iq, eq, flexibility, agility,
             coordination, new Family());
    }

    protected Entity(int hp, int defense, int attack, int attackSpeed, int speed,
                     int iq, int eq, int flexibility, int agility, int coordination,
                     Family family) {
        this(0, 0, 0, 0, 0, family);
        this.hp = Math.max(0, hp);
        this.def = defense;
        this.atk = attack;
        this.atkSpd = attackSpeed;
        this.spd = speed;
        this.iq = iq;
        this.eq = eq;
        this.flexibility = flexibility;
        this.agility = agility;
        this.coordination = coordination;
    }

    private void setEntityFamily(Family family) {
        this.entityFamily = family == null ? new Family() : family;
    }

    private void generateIdentity(int id, String name) {
        identity.setId(id);
        identity.setName(name);
    }

    public void setFamily(Family family) { setEntityFamily(family); }
    public void generateId(int id, String name) { generateIdentity(id, name); }
    public Identity getIdentity() { return identity; }
    public Level getLevel() { return levels; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = Math.max(0, hp); }
    protected void takeDamage(int amount) { setHp(getHp() - amount); }
    protected void takeNonNegativeDamage(int amount) {
        setHp(getHp() - Math.max(0, amount));
    }
    public int getDefense() { return def; }
    public void setDefense(int def) { this.def = def; }
    public int getAttack() { return atk; }
    public void setAttack(int atk) { this.atk = atk; }
    public int getAttackSpeed() { return atkSpd; }
    public void setAttackSpeed(int atkSpd) { this.atkSpd = atkSpd; }
    public int getSpeed() { return spd; }
    public void setSpeed(int spd) { this.spd = spd; }
    public int getIq() { return iq; }
    public void setIq(int iq) { this.iq = iq; }
    public int getEq() { return eq; }
    public void setEq(int eq) { this.eq = eq; }
    public int getFlexibility() { return flexibility; }
    public void setFlexibility(int flexibility) { this.flexibility = flexibility; }
    public int getAgility() { return agility; }
    public void setAgility(int agility) { this.agility = agility; }
    public int getCoordination() { return coordination; }
    public void setCoordination(int coordination) { this.coordination = coordination; }

    public int getEquipmentCount() { return equipCounter; }
    public int getInventoryCount() { return invCounter; }
    public int getItemCount() { return itemCounter; }
    public int getSkillCount() { return skillCounter; }
    public int getBehaviorCount() { return behaviorCounter; }

    private void pushEquipment(Equipment equipment) {
        if (equipSlot != null && equipment != null && equipCounter < equipSlot.length) {
            equipSlot[equipCounter++] = equipment;
        }
    }

    private void pushObject(Item object) {
        if (inventory != null && object != null && invCounter < inventory.length) {
            inventory[invCounter++] = object;
        }
    }

    private void pushItem(Material item) {
        if (itemSlot != null && item != null && itemCounter < itemSlot.length) {
            itemSlot[itemCounter++] = item;
        }
    }

    private void pushSkill(Skill skill) {
        if (skillSlot != null && skill != null && skillCounter < skillSlot.length) {
            skillSlot[skillCounter++] = skill;
        }
    }

    private void pushEntityBehavior(EntityBehavior enBehavior) {
        if (behavior != null && enBehavior != null && behaviorCounter < behavior.length) {
            behavior[behaviorCounter++] = enBehavior;
        }
    }

    private void pushEntityFamilialBehavior() {
        int behaviorCount = entityFamily.getBehaviorCount();
        for (int i = 0; i < behaviorCount; i++) {
            pushEntityBehavior(entityFamily.returnBehavior(i));
        }
    }

    public void pushEquip(Equipment equip) { pushEquipment(equip); }
    public void pushObj(Item object) { pushObject(object); }
    public void pushIt(Material item) { pushItem(item); }
    public void pushSkillSlot(Skill skill) { pushSkill(skill); }
    public void pushBehavior(EntityBehavior behavior) { pushEntityBehavior(behavior); }
    public void pushFamilialBehavior() { pushEntityFamilialBehavior(); }

    private Equipment returnEquipment(int slot) {
        if (equipSlot == null || slot < 0 || slot >= equipCounter) return null;
        return equipSlot[slot];
    }

    private Item returnObject(int slot) {
        if (inventory == null || slot < 0 || slot >= invCounter) return null;
        return inventory[slot];
    }

    private Material returnItem(int slot) {
        if (itemSlot == null || slot < 0 || slot >= itemCounter) return null;
        return itemSlot[slot];
    }

    private Skill returnSkill(int slot) {
        if (skillSlot == null || slot < 0 || slot >= skillCounter) return null;
        return skillSlot[slot];
    }

    private EntityBehavior returnEntityBehavior(int slot) {
        if (behavior == null || slot < 0 || slot >= behaviorCounter) return null;
        return behavior[slot];
    }

    public Equipment returnEquip(int slot) { return returnEquipment(slot); }
    public Item returnObj(int slot) { return returnObject(slot); }
    public Material returnIt(int slot) { return returnItem(slot); }
    public Skill returnSkillSlot(int slot) { return returnSkill(slot); }
    public EntityBehavior returnBehavior(int slot) { return returnEntityBehavior(slot); }

    private Equipment popAndReturnEquipment() {
        if (equipSlot == null || equipCounter <= 0) return null;
        Equipment temp = equipSlot[--equipCounter];
        equipSlot[equipCounter] = null;
        return temp;
    }

    private Item popAndReturnObject() {
        if (inventory == null || invCounter <= 0) return null;
        Item temp = inventory[--invCounter];
        inventory[invCounter] = null;
        return temp;
    }

    private Material popAndReturnItem() {
        if (itemSlot == null || itemCounter <= 0) return null;
        Material temp = itemSlot[--itemCounter];
        itemSlot[itemCounter] = null;
        return temp;
    }

    private Skill popAndReturnSkill() {
        if (skillSlot == null || skillCounter <= 0) return null;
        Skill temp = skillSlot[--skillCounter];
        skillSlot[skillCounter] = null;
        return temp;
    }

    private EntityBehavior popAndReturnEntityBehavior() {
        if (behavior == null || behaviorCounter <= 0) return null;
        EntityBehavior temp = behavior[--behaviorCounter];
        behavior[behaviorCounter] = null;
        return temp;
    }

    public Equipment popAndReturnEquip() { return popAndReturnEquipment(); }
    public Item popAndReturnObj() { return popAndReturnObject(); }
    public Material popAndReturnIt() { return popAndReturnItem(); }
    public Skill popAndReturnSkillSlot() { return popAndReturnSkill(); }
    public EntityBehavior popAndReturnBehavior() { return popAndReturnEntityBehavior(); }

    private void popEquipment() { if (equipSlot != null && equipCounter > 0) equipSlot[--equipCounter] = null; }
    private void popObject() { if (inventory != null && invCounter > 0) inventory[--invCounter] = null; }
    private void popItem() { if (itemSlot != null && itemCounter > 0) itemSlot[--itemCounter] = null; }
    private void popSkill() { if (skillSlot != null && skillCounter > 0) skillSlot[--skillCounter] = null; }
    private void popEntityBehavior() { if (behavior != null && behaviorCounter > 0) behavior[--behaviorCounter] = null; }

    public void popEquip() { popEquipment(); }
    public void popObj() { popObject(); }
    public void popIt() { popItem(); }
    public void popSkillSlot() { popSkill(); }
    public void popBehavior() { popEntityBehavior(); }
}