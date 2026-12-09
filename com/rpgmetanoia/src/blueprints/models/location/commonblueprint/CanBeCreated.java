package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeCreated {
    boolean creatable();
    boolean creatable(Identity anyId);
    boolean creatable(Identity[] anyIDs);
    int createLimit();
    CanBeCreated create();
    CanBeCreated createWith(Identity anyId);
    CanBeCreated createBy(Identity createMethodId);
    CanBeCreated createThroughRequired();
}
