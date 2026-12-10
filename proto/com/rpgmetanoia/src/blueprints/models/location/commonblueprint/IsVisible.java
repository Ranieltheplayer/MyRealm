package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface IsVisible {
    boolean isVisible();
    boolean isVisibleTo(Identity anyId);
    boolean isVisibleTo(Identity[] anyIDs);
    int visibilityLimit();
    void show();
    void showTo(Identity anyId);
    void showTo(Identity[] anyIDs);
    void showBy(Identity showMethodId);
    void showThrough(Identity medium);
    void showThroughRequired();
}
