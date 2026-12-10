package com.rpgmetanoia.src.models.entity.systementity.shops;

import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.entity.*;

public class UncomprehendableGuy extends Entity 
implements 
CanBeDamaged,
CanAttack,
HasHealth
{
    public UncomprehendableGuy(int skillSlot, int behaviorSlots) {
        super(0, 0, 0, skillSlot, behaviorSlots);
    }
  
    public UncomprehendableGuy(int hp, int defense, int attack, int attackSpeed, int speed,
                     int iq, int eq, int flexibility, int agility, int coordination) {
        super(hp, defense, attack, attackSpeed, speed,
              iq, eq, flexibility, agility, coordination);
    }

    @Override
    public void getDamaged(int atkAmount) {
        takeNonNegativeDamage(atkAmount);
    }

    public void pushSkill(Skill skill) { pushSkillSlot(skill); }

    public Skill returnSkill() { return returnSkillSlot(0); }

    public Skill popAndReturnSkill() { return popAndReturnSkillSlot(); }

    public void popSkill() { popSkillSlot(); }
}
