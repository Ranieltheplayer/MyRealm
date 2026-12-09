package com.rpgmetanoia.src.models.entity;

import com.rpgmetanoia.src.behavior.types.EntityBehavior;
import com.rpgmetanoia.src.common.models.submodels.Family;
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
    public Player(int equipmentSlots, int inventorySlots, int itemSlots, int skillSlot, int behaviorSlots) {
        super(equipmentSlots, inventorySlots, itemSlots, skillSlot, behaviorSlots);
    }

    public Player(int hp, int defense, int attack, int attackSpeed, int speed,
                     int iq, int eq, int flexibility, int agility, int coordination, Family family) {
        super(hp, defense, attack, attackSpeed, speed,
              iq, eq, flexibility, agility, coordination, family);
    }

    @Override
    public int attack() { return super.getAttack(); }

    @Override
    public void getDamaged(int atkAmount) {
        setHp(getHp() - Math.max(0, atkAmount));
    }

    public void pushEq(Equipment equip) { pushEquip(equip); }
    public void pushItem(Item object) { pushObj(object); }
    public void pushMat(Material item) { pushIt(item); }
    public void pushS(Skill skill) { pushSkillSlot(skill); }
    public void pushBehavior(EntityBehavior behavior) { super.pushBehavior(behavior); }
    public void pushFamilialBehavior() { super.pushFamilialBehavior(); }

    public Equipment returnEq(int slot) { return returnEquip(slot); }
    public Item returnItem(int slot) { return returnObj(slot); }
    public Material returnMaterial(int slot) { return returnIt(slot); }
    public Skill returnS() { return returnSkillSlot(0); }
    public EntityBehavior returnBehavior(int slot) { return super.returnBehavior(slot); }

    public Equipment popAndReturnEq() { return popAndReturnEquip(); }
    public Item popAndReturnItem() { return popAndReturnObj(); }
    public Material popAndReturnMat() { return popAndReturnIt(); }
    public Skill popAndReturnS() { return popAndReturnSkillSlot(); }
    public EntityBehavior popAndReturnBehavior() { return super.popAndReturnBehavior(); }

    public void popEq() { popEquip(); }
    public void popItem() { popObj(); }
    public void popMat() { popIt(); }
    public void popSkill() { popSkillSlot(); }
    public void popBehavior() { super.popBehavior(); }
}