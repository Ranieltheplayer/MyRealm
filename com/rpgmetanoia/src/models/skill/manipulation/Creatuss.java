package com.rpgmetanoia.src.models.skill.manipulation;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Item;
import com.rpgmetanoia.src.common.models.Skill;
import com.rpgmetanoia.src.common.models.submodels.behavior.SkillBehavior;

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
  public Skill createDerivation() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }

  @Override
  public void manageDerivation() {
    throw new UnsupportedOperationException("Skill hierarchy behavior has not been implemented");
  }

  @Override
  public Item manipulate(Identity anyID, Identity methodID) {
    throw new UnsupportedOperationException("Unimplemented method 'manipulate'");
  }

  @Override
  public void manipulate(Identity anyID) {
    throw new UnsupportedOperationException("Unimplemented method 'manipulate'");
  }
}