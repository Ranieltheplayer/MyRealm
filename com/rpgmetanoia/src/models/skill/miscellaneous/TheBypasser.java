package com.rpgmetanoia.src.models.skill.miscellaneous;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Skill;

import com.rpgmetanoia.src.blueprints.models.skill.coverage.*;
import com.rpgmetanoia.src.blueprints.models.skill.hierarchy.*;
import com.rpgmetanoia.src.blueprints.models.skill.type.*;

public class TheBypasser extends Skill
implements
Miscellaneous,
Derivation,
Unique,
Custom {

  public TheBypasser(int behaviorCapacity) {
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
  





  @Override
  public void execute() {
    throw new UnsupportedOperationException("Skill action has not been implemented");
  }

  @Override
  public Identity referToOrigin() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'referToOrigin'");
  }
}