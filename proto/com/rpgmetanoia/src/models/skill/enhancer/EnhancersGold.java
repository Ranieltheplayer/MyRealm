package com.rpgmetanoia.src.models.skill.enhancer;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Skill;

import com.rpgmetanoia.src.blueprints.models.skill.coverage.*;
import com.rpgmetanoia.src.blueprints.models.skill.hierarchy.*;
import com.rpgmetanoia.src.blueprints.models.skill.type.*;

public class EnhancersGold extends Skill
implements
Enhance,
Derivation,
Unique,
Specific {

  public EnhancersGold(int behaviorCapacity) {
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
  public void enhance(Identity anyId) {
    throw new UnsupportedOperationException("Skill action has not been implemented");
  }

  @Override
  public Identity referToOrigin() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }
}