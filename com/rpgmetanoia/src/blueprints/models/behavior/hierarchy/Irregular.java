package com.rpgmetanoia.src.blueprints.models.behavior.hierarchy;

import com.rpgmetanoia.src.models.Identity;

public interface Irregular {
  boolean isOverridable();
  boolean isOverridable(Identity behaviorId);
  boolean isOverridable(Identity[] behaviorIDs);
  void overrideBehavior();
  void overrideBehavior(Identity behaviorId);
  void overrideBehavior(Identity[] behaviorIDs);
}
