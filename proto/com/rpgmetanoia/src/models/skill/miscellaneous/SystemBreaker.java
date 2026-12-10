package com.rpgmetanoia.src.models.skill.miscellaneous;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Skill;

import com.rpgmetanoia.src.blueprints.models.skill.coverage.*;
import com.rpgmetanoia.src.blueprints.models.skill.hierarchy.*;
import com.rpgmetanoia.src.blueprints.models.skill.type.*;

public class SystemBreaker extends Skill
implements
Miscellaneous,
Original,
Ultimate,
Custom {

  public SystemBreaker(int behaviorCapacity) {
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
  public Skill createDerivation() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }

  @Override
  public void manageDerivation() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }
}