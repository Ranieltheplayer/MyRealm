package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeModified {
    boolean canBeModified();
    boolean canBeModified(Identity anyId);
    boolean canBeModified(Identity[] anyIDs);
    int modificationLimit();
    void modify();
    void modifyWith(Identity anyId);
    void modifyWith(Identity[] anyIDs);
    void modifyBy(Identity modifyMethodId);
    void modifyBy(Identity[] modifyMethodIDs);
    void modifyThroughRequired();
}
