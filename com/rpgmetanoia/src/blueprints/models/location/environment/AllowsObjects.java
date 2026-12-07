package com.rpgmetanoia.src.blueprints.models.location.environment;

import com.rpgmetanoia.src.models.Identity;

public interface AllowsObjects {
    boolean allowsObject();
    boolean allowsObject(Identity anyID);
    boolean allowsObject(Identity[] groupOfID);
    int objectLimit();
    void allowObject();
    void allowObject(Identity anyID);
    void allowObject(Identity[] groupOfID);
    void allowObjectThroughRequired();
}
