package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeLocated {
    boolean canBeLocated();
    boolean canBeLocatedWith(Identity anyID);
    boolean canBeLocatedThrough(Identity anyID);
    boolean canBeLocatedBy(Identity locateMethod);
    int locateLimit();
    CanBeLocated locate();
    CanBeLocated locateWith(Identity anyID);
    CanBeLocated locateBy(Identity locateMethodID);
    CanBeLocated locateThroughRequired();
}
