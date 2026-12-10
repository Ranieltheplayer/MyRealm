package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeInteracted {
    boolean interactable();
    boolean interactable(Identity anyId);
    boolean interactable(Identity[] anyIDs);
    int interactLimit();
    void interact();
    void interactWith(Identity anyId);
    void interactWithGroup(Identity[] anyIDs);
    void interactBy(Identity interactMethodId);
    void interactThroughRequired();
}
