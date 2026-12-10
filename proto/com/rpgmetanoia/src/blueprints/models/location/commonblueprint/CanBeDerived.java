package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeDerived {
    boolean derivable();
    boolean derivable(Identity anyId);
    boolean derivable(Identity[] anyIDs);
    int deriveLimit();
    CanBeDerived derive();
    CanBeDerived deriveFrom(Identity anyId);
    CanBeDerived deriveFromGroup(Identity[] anyIDs);
}
