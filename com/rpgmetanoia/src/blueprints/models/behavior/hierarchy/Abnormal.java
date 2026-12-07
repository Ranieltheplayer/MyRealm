package com.rpgmetanoia.src.blueprints.models.behavior.hierarchy;

import com.rpgmetanoia.src.models.Identity;

public interface Abnormal {
  boolean isOverridable();
  boolean isOverridable(Identity behaviorID);
  boolean isOverridable(Identity[] behaviorIDs);
  void overrideBehavior();
  void overrideBehavior(Identity behaviorID);
  void overrideBehavior(Identity[] behaviorIDs);
}
