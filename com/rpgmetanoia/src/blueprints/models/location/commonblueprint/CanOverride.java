package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanOverride {
    boolean canOverride();
    boolean canOverride(Identity overridable);
    boolean canOverride(Identity[] overridables);
    int overrideLimit();
    void override();
    void override(Identity overridable);
    void override(Identity[] overridables);
}
