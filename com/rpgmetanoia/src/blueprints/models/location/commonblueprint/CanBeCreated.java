package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeCreated {
    boolean creatable();
    boolean creatable(Identity anyID);
    boolean creatable(Identity[] anyIDs);
    int createLimit();
    CanBeCreated create();
    CanBeCreated createWith(Identity anyID);
    CanBeCreated createBy(Identity createMethodID);
    CanBeCreated createThroughRequired();
}
