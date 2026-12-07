package com.rpgmetanoia.src.models.entity.npc.earth.newfor.danger;

import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.entity.*;
import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.behavior.EntityBehavior;

public class FacialMonstrosity extends Entity 
implements 
CanBeDamaged,
CanAttack,
HasHealth
{
    public FacialMonstrosity(int SkillSlot, int behaviorSlots) {
        super(0, 0, 0, SkillSlot, behaviorSlots);
    }

    public FacialMonstrosity(int hp, int defense, int attack, int attackSpeed, int speed,
                     int iq, int eq, int flexibility, int agility, int coordination) {
        super(hp, defense, attack, attackSpeed, speed,
              iq, eq, flexibility, agility, coordination);
    }

    @Override
    public int attack() { return super.getAttack(); }
    @Override
    public int attackWith(int slotNum) { return attack(); }
    @Override
    public int attackWith(com.rpgmetanoia.src.models.Identity anyID) { return attack(); }
    @Override
    public int attackBy(int slotNum) { return attack(); }
    @Override
    public int attackBy(com.rpgmetanoia.src.models.Identity anyID) { return attack(); }
    @Override
    public int attackThroughRequired(int slotNum) { return attack(); }
    @Override
    public int attackThroughRequired(com.rpgmetanoia.src.models.Identity anyID) { return attack(); }

    @Override
    public void getDamaged(int atkAmount) {
        setHP(getHP() - Math.max(0, atkAmount));
    }

    public void pushSkill(Skill skill) { pushSkillSlot(skill); }
    public void pushBeh(EntityBehavior behavior) { pushBehavior(behavior); }
    public void pushFamBeh() { pushFamilialBehavior(); }

    public Skill returnSkill() { return returnSkillSlot(0); }
    public EntityBehavior returnBeh(int slot) { return returnBehavior(slot); }

    public Skill popAndReturnSkill() { return popAndReturnSkillSlot(); }
    public EntityBehavior popAndReturnBeh() { return popAndReturnBehavior(); }

    public void popSkill() { popSkillSlot(); }
    public void popBeh() { popBehavior(); }
}