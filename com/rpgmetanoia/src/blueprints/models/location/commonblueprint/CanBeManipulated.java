package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeManipulated {
    boolean canBeManipulated();
    boolean canBeManipulated(Identity anyID);
    boolean canBeManipulated(Identity[] anyIDs);
    int manipulationLimit();
    void manipulate();
    void manipulateWith(Identity anyID);
    void manipulateWith(Identity[] anyIDs);
    void manipulateBy(Identity manipulationMethodID);
    void manipulateBy(Identity[] manipulationMethodIDs);
    void manipulateThroughRequired();
}
