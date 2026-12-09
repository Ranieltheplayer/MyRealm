package com.rpgmetanoia.src.models.skill.manipulation;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Item;
import com.rpgmetanoia.src.common.models.Skill;
import com.rpgmetanoia.src.behavior.types.SkillBehavior;

import com.rpgmetanoia.src.blueprints.models.skill.coverage.*;
import com.rpgmetanoia.src.blueprints.models.skill.hierarchy.*;
import com.rpgmetanoia.src.blueprints.models.skill.type.*;

public class Creatuss extends Skill
implements
Manipulation,
Original,
Ultimate,
Area {

  public Creatuss(int behaviorCapacity) {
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
  public Skill createDerivation() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }

  @Override
  public void manageDerivation() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }

  @Override
  public Item manipulate(Identity anyId, Identity methodId) {
    throw new UnsupportedOperationException("Unimplemented method 'manipulate'");
  }

  @Override
  public void manipulate(Identity anyId) {
    throw new UnsupportedOperationException("Unimplemented method 'manipulate'");
  }
}