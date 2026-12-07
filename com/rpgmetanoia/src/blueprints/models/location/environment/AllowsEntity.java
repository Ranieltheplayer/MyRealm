package com.rpgmetanoia.src.blueprints.models.location.environment;

import com.rpgmetanoia.src.models.Identity;

public interface AllowsEntity {
    boolean allowsEntity();
    boolean allowsEntity(Identity anyID);
    boolean allowsEntity(Identity[] groupOfID);
    int entityLimit();
    void allowEntity();
    void allowEntity(Identity anyID);
    void allowEntity(Identity[] groupOfID);
    void allowEntityThroughRequired();
}
