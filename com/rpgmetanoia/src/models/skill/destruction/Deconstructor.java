package com.rpgmetanoia.src.models.skill.destruction;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Skill;
import com.rpgmetanoia.src.common.models.submodels.behavior.SkillBehavior;

import com.rpgmetanoia.src.blueprints.models.skill.coverage.*;
import com.rpgmetanoia.src.blueprints.models.skill.hierarchy.*;
import com.rpgmetanoia.src.blueprints.models.skill.type.*;

public class Deconstructor extends Skill
implements
Destruction,
Derivation,
Unique,
Specific {

  public Deconstructor(int behaviorCapacity) {
    super(behaviorCapacity);
  }

  public void genID(int id, String name) {
    generateID(id, name);
  }
  public Identity getID() {
    return getIdentity();
  }
  
  public int getBehCount() {
    return getBehaviorCount();
  }
  
  public void pushBeh(SkillBehavior behavior) {
    pushBehavior(behavior);
  }
  public SkillBehavior returnBeh(int slot) {
    return returnBehavior(slot);
  }
  public SkillBehavior popAndReturnBeh() {
    return popAndReturnBehavior();
  }
  public void popBeh() {
    popBehavior();
  }

  @Override
  public void destroy(Identity anyID) {
    throw new UnsupportedOperationException("Skill action has not been implemented");
  }

  @Override
  public Identity referToOrigin() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }
}