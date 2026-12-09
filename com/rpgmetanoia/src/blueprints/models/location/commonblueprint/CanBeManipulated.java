package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeManipulated {
    boolean canBeManipulated();
    boolean canBeManipulated(Identity anyId);
    boolean canBeManipulated(Identity[] anyIDs);
    int manipulationLimit();
    void manipulate();
    void manipulateWith(Identity anyId);
    void manipulateWith(Identity[] anyIDs);
    void manipulateBy(Identity manipulationMethodId);
    void manipulateBy(Identity[] manipulationMethodIDs);
    void manipulateThroughRequired();
}
