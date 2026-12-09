package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanInteract {
    boolean canInteract();
    boolean canInteract(Identity anyId);
    boolean canInteract(Identity[] anyIDs);
    int interactLimit();
    void respond();
    void respondTo(Identity anyId);
    void respondToGroup(Identity[] anyIDs);
    void respondBy(Identity respondMethodId);
    void respondThroughRequired();
}
