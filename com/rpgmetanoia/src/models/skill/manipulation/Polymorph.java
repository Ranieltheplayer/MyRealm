package com.rpgmetanoia.src.models.skill.manipulation;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Item;
import com.rpgmetanoia.src.common.models.Skill;
import com.rpgmetanoia.src.behavior.types.SkillBehavior;

import com.rpgmetanoia.src.blueprints.models.skill.coverage.*;
import com.rpgmetanoia.src.blueprints.models.skill.hierarchy.*;
import com.rpgmetanoia.src.blueprints.models.skill.type.*;

public class Polymorph extends Skill
implements
Manipulation,
Derivation,
Unique,
Specific {

  public Polymorph(int behaviorCapacity) {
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
  public void manipulate(Identity anyId) {
    throw new UnsupportedOperationException("Skill action has not been implemented");
  }

  @Override
  public Item manipulate(Identity anyId, Identity methodId) {
   throw new UnsupportedOperationException("Skill action has not been implemented");
  }

  @Override
  public Identity referToOrigin() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'referToOrigin'");
  }
}