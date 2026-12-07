package com.rpgmetanoia.src.models.entity.npc.earth.newfor.danger;

import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.entity.*;
import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.behavior.EntityBehavior;

public class BacteriumEsphillises extends Entity 
implements 
CanBeDamaged,
CanAttack,
HasHealth
{
    public BacteriumEsphillises(int SkillSlot, int behaviorSlots) {
        super(0, 0, 0, SkillSlot, behaviorSlots);
    }

    public BacteriumEsphillises(int hp, int defense, int attack, int attackSpeed, int speed,
                     int iq, int eq, int flexibility, int agility, int coordination) {
        super(hp, defense, attack, attackSpeed, speed,
              iq, eq, flexibility, agility, coordination);
    }

    @Override
    public int attack() { return super.getAttack(); }
    public int attackWith(int slotNum) {}
    public int attackWith(Identity anyID) {}
    public int attackBy(int slotNum) {}
    public int attackBy(Identity anyID) {}
    public int attackThroughRequired(int slotNum) {}
    public int attackThroughRequired(Identity anyID) {}

    @Override
    public void getDamaged(int atkAmount) {
        super.setHP( super.getHP()-atkAmount );
    }

    public void pushSkill(Skill skill) { pushSkillSlot(skill); }
    public void pushBeh(EntityBehavior behavior) { pushBehavior(behavior); }
    public void pushFamBeh() { pushFamilialBehavior(); }

    public Skill returnSkill() { returnSkillSlot(0); }
    public EntityBehavior returnBeh(int slot) { return returnBehavior(slot); }

    public Skill popAndReturnSkill() { popAndReturnSkillSlot(); }
    public EntityBehavior popAndReturnBeh() { return popAndReturnBehavior(); }

    public void popSkill() { popSkillSlot(); }
    public void popBeh() { popBehavior(); }
}