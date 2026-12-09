package com.rpgmetanoia.src.models.entity.npc.earth.newfor.danger;

import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.entity.*;
import com.rpgmetanoia.src.behavior.types.EntityBehavior;

public class BacteriumEsphillises extends Entity 
implements 
CanBeDamaged,
CanAttack,
HasHealth
{
    public BacteriumEsphillises(int skillSlot, int behaviorSlots) {
        super(0, 0, 0, skillSlot, behaviorSlots);
    }

    public BacteriumEsphillises(int hp, int defense, int attack, int attackSpeed, int speed,
                     int iq, int eq, int flexibility, int agility, int coordination) {
        super(hp, defense, attack, attackSpeed, speed,
              iq, eq, flexibility, agility, coordination);
    }

    @Override
    public int attack() { return super.getAttack(); }

    @Override
    public void getDamaged(int atkAmount) {
        super.setHp( super.getHp()-atkAmount );
    }

    public void pushSkill(Skill skill) { pushSkillSlot(skill); }
    public void pushBehavior(EntityBehavior behavior) { super.pushBehavior(behavior); }
    public void pushFamilialBehavior() { super.pushFamilialBehavior(); }
 
    public Skill returnSkill(int slot) { return returnSkillSlot(slot); }
    public EntityBehavior returnBehavior(int slot) { return super.returnBehavior(slot); }

    public Skill popAndReturnSkill() { return popAndReturnSkillSlot(); }
    public EntityBehavior popAndReturnBehavior() { return super.popAndReturnBehavior(); }

    public void popSkill() { popSkillSlot(); }
    public void popBehavior() { super.popBehavior(); }
}