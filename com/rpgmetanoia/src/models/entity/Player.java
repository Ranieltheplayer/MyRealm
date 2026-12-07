package com.rpgmetanoia.src.models.entity;

import com.rpgmetanoia.src.common.models.submodels.behavior.EntityBehavior;
import com.rpgmetanoia.src.common.models.submodels.Family;
import com.rpgmetanoia.src.common.models.submodels.behavior.*;
import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.entity.*;

public class Player extends Entity 
implements 
CanBeDamaged,
CanAttack,
HasHealth,
HasInventory,
HasItemSlots,
HasEquipmentSlots,
HasCurrency,
CanObtain,
CanEquip
{
    Family playerFamily;

    public Player(int equipmentSlots, int inventorySlots, int itemSlots, int SkillSlot, int behaviorSlots) {
        super(equipmentSlots, inventorySlots, itemSlots, SkillSlot, behaviorSlots);
        this.playerFamily = new Family();
        setFamily(playerFamily);
    }

    public Player(int hp, int defense, int attack, int attackSpeed, int speed,
                     int iq, int eq, int flexibility, int agility, int coordination, Family family) {
        super(hp, defense, attack, attackSpeed, speed,
              iq, eq, flexibility, agility, coordination);
        this.playerFamily = family == null ? new Family() : family;
        setFamily(playerFamily);
    }

    @Override
    public int attack() { return super.getAttack(); }

    @Override
    public void getDamaged(int atkAmount) {
        setHP(getHP() - Math.max(0, atkAmount));
    }

    public void pushEq(Equipment equip) { pushEquip(equip); }
    public void pushItem(Item object) { pushObj(object); }
    public void pushMat(Material item) { pushIt(item); }
    public void pushS(Skill skill) { pushSkillSlot(skill); }
    public void pushBeh(EntityBehavior behavior) { pushBehavior(behavior); }
    public void pushFamBeh() { pushFamilialBehavior(); }

    public Equipment returnEq(int slot) { return returnEquip(slot); }
    public Item returnItem(int slot) { return returnObj(slot); }
    public Material returnMaterial(int slot) { return returnIt(slot); }
    public Skill returnS() { return returnSkillSlot(0); }
    public EntityBehavior returnBeh(int slot) { return returnBehavior(slot); }

    public Equipment popAndReturnEq() { return popAndReturnEquip(); }
    public Item popAndReturnItem() { return popAndReturnObj(); }
    public Material popAndReturnMat() { return popAndReturnIt(); }
    public Skill popAndReturnS() { return popAndReturnSkillSlot(); }
    public EntityBehavior popAndReturnBeh() { return popAndReturnBehavior(); }

    public void popEq() { popEquip(); }
    public void popItem() { popObj(); }
    public void popMat() { popIt(); }
    public void popSkill() { popSkillSlot(); }
    public void popBeh() { popBehavior(); }
}