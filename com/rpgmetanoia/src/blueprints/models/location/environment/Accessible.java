package com.rpgmetanoia.src.blueprints.models.location.environment;

import com.rpgmetanoia.src.models.Identity;

public interface Accessible {
    boolean isAccessible();
    boolean isAccessibleTo(Identity anyID);
    boolean isAccessibleToGroup(Identity[] groupID);
    int accessLimit();
    boolean giveAccess();
    void giveAccessTo(Identity anyID);
    void giveAccessToGroup(Identity[] groupOfID);
    void giveAccessThroughRequired();
    boolean removeAccess();
    void removeAccessFrom(Identity anyID);
    void removeAccessFromGroup(Identity[] groupOfID);
    void removeAccessThroughRequired();
}
