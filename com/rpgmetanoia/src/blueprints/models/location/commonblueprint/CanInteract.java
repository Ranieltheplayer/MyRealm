package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanInteract {
    boolean canInteract();
    boolean canInteract(Identity anyID);
    boolean canInteract(Identity[] anyIDs);
    int interactLimit();
    void respond();
    void respondTo(Identity anyID);
    void respondToGroup(Identity[] anyIDs);
    void respondBy(Identity respondMethodID);
    void respondThroughRequired();
}
