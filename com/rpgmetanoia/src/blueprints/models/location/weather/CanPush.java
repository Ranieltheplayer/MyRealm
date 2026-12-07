package com.rpgmetanoia.src.blueprints.models.location.weather;

import com.rpgmetanoia.src.models.Identity;

public interface CanPush {
    boolean canPush();
    boolean canPush(Identity anyID);
    boolean canPush(Identity[] groupOfIDs);
    int pushLimit();
    void push();
    void push(Identity anyID);
    void push(Identity[] groupOfIDs);
    void pushThroughRequired();
}
