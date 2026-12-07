package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface IsVisible {
    boolean isVisible();
    boolean isVisibleTo(Identity anyID);
    boolean isVisibleTo(Identity[] anyIDs);
    int visibilityLimit();
    void show();
    void showTo(Identity anyID);
    void showTo(Identity[] anyIDs);
    void showBy(Identity showMethodID);
    void showThrough(Identity medium);
    void showThroughRequired();
}
