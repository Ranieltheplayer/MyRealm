package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeLocated {
    boolean canBeLocated();
    boolean canBeLocatedWith(Identity anyId);
    boolean canBeLocatedThrough(Identity anyId);
    boolean canBeLocatedBy(Identity locateMethod);
    int locateLimit();
    CanBeLocated locate();
    CanBeLocated locateWith(Identity anyId);
    CanBeLocated locateBy(Identity locateMethodId);
    CanBeLocated locateThroughRequired();
}
