package com.rpgmetanoia.src.models.skill.defense;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Skill;
import com.rpgmetanoia.src.behavior.types.SkillBehavior;

import com.rpgmetanoia.src.blueprints.models.skill.coverage.*;
import com.rpgmetanoia.src.blueprints.models.skill.hierarchy.*;
import com.rpgmetanoia.src.blueprints.models.skill.type.*;

public class Barrier extends Skill
implements
Defensive,
Derivation,
Rare,
Area {

  public Barrier(int behaviorCapacity) {
    super(behaviorCapacity);
  }

  public void genId(int id, String name) {
    generateId(id, name);
  }
  public Identity getId() {
    return getIdentity();
  }
  
  public int getBehCount() {
    return getBehaviorCount();
  }
  
  public void pushBehavior(SkillBehavior behavior) {
    super.pushBehavior(behavior);
  }
  public SkillBehavior returnBehavior(int slot) {
    return super.returnBehavior(slot);
  }
  public SkillBehavior popAndReturnBehavior() {
    return super.popAndReturnBehavior();
  }
  public void popBehavior() {
    super.popBehavior();
  }

  @Override
  public void defend() {
    throw new UnsupportedOperationException("Skill action has not been implemented");
  }

  @Override
  public Identity referToOrigin() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }
}