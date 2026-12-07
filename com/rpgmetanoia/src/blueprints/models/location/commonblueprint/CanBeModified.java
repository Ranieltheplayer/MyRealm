package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeModified {
    boolean canBeModified();
    boolean canBeModified(Identity anyID);
    boolean canBeModified(Identity[] anyIDs);
    int modificationLimit();
    void modify();
    void modifyWith(Identity anyID);
    void modifyWith(Identity[] anyIDs);
    void modifyBy(Identity modifyMethodID);
    void modifyBy(Identity[] modifyMethodIDs);
    void modifyThroughRequired();
}
