package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CanBeInteracted {
    boolean interactable();
    boolean interactable(Identity anyID);
    boolean interactable(Identity[] anyIDs);
    int interactLimit();
    void interact();
    void interactWith(Identity anyID);
    void interactWithGroup(Identity[] anyIDs);
    void interactBy(Identity interactMethodID);
    void interactThroughRequired();
}
