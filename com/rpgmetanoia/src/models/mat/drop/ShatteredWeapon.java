package com.rpgmetanoia.src.models.mat.drop;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Material;
import com.rpgmetanoia.src.behavior.types.MaterialBehavior;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.*;
import com.rpgmetanoia.src.blueprints.models.itemandmaterial.Throwable;

public class ShatteredWeapon extends Material
implements
Consumable, 
Ingredient,
Obtainable,
Discardable,
Throwable
{
  public ShatteredWeapon(int behaviorCapacity) {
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
  
  public void pushBehavior(MaterialBehavior behavior) {
    super.pushBehavior(behavior);
  }
  public MaterialBehavior returnBehavior(int slot) {
    return super.returnBehavior(slot);
  }
  public MaterialBehavior popAndReturnBehavior() {
    return super.popAndReturnBehavior();
  }
  public void popBehavior() {
    super.popBehavior();
  }
}