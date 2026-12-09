package com.rpgmetanoia.src.models.entity.npc.earth.vulcaenaec.mountlaecaenae;

import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.entity.*;

public class AshProdus extends Entity 
implements 
CanBeDamaged,
CanAttack,
HasHealth
{
    public AshProdus(int skillSlot, int behaviorSlots) {
        super(0, 0, 0, skillSlot, behaviorSlots);
    }

    public AshProdus(int hp, int defense, int attack, int attackSpeed, int speed,
                     int iq, int eq, int flexibility, int agility, int coordination) {
        super(hp, defense, attack, attackSpeed, speed,
              iq, eq, flexibility, agility, coordination);
    }
 

    @Override
    public void getDamaged(int atkAmount) {
        takeDamage(atkAmount);
    }

    public void pushSkill(Skill skill) { pushSkillSlot(skill); }

    public Skill returnSkill(int slot) { return returnSkillSlot(slot); }

    public Skill popAndReturnSkill() { return popAndReturnSkillSlot(); }

    public void popSkill() { popSkillSlot(); }
}