package com.rpgmetanoia.src.blueprints.models.location.weather;

import com.rpgmetanoia.src.models.Identity;

public interface CanPull {
    boolean canPull();
    boolean canPull(Identity anyID);
    boolean canPull(Identity[] groupOfIDs);
    int pullLimit();
    void pull();
    void pull(Identity anyID);
    void pull(Identity[] groupOfIDs);
    void pullThroughRequired();
}
