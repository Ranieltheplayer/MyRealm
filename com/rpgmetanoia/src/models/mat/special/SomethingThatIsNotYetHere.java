package com.rpgmetanoia.src.models.mat.special;

import com.rpgmetanoia.src.blueprints.models.itemandmaterial.Throwable;
import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Material;
import com.rpgmetanoia.src.common.models.submodels.behavior.MaterialBehavior;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;

public class SomethingThatIsNotYetHere extends Material
implements
Consumable, 
Ingredient,
Obtainable,
Discardable,
Throwable
{
  public SomethingThatIsNotYetHere(int behaviorCapacity) {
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
  
  public void pushBeh(MaterialBehavior behavior) {
    pushBehavior(behavior);
  }
  public MaterialBehavior returnBeh(int slot) {
    return returnBehavior(slot);
  }
  public MaterialBehavior popAndReturnBeh() {
    return popAndReturnBehavior();
  }
  public void popBeh() {
    popBehavior();
  }
}