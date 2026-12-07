package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

public interface IsOverridable {
    boolean canBeOverridden();
    boolean canBeOverridden(CanOverride overrider);
    boolean canBeOverridden(CanOverride[] overriders);
    int overrideLimit();
}
