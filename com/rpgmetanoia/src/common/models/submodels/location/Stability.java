package com.rpgmetanoia.src.common.models.submodels.location;

import com.rpgmetanoia.src.common.models.submodels.behavior.StabilityBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Stability {
    private final Identity identity = new Identity();
    private int behaviorCounter;
    private final StabilityBehavior[] behavior;

    public Stability() {
        this(0);
    }

    public Stability(int behaviorCapacity) {
        behavior = new StabilityBehavior[Math.max(0, behaviorCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setID(id);
        identity.setName(name);
    }

    public void generateID(int id, String name) {
        generateIdentity(id, name);
    }

    public Identity getIdentity() { return identity; }
    public int getBehaviorCount() { return behaviorCounter; }

    private void pushStbBehavior(StabilityBehavior stbBehavior) {
        if (stbBehavior == null || behaviorCounter >= behavior.length) return;
        behavior[behaviorCounter++] = stbBehavior;
    }

    public void pushBehavior(StabilityBehavior stabilityBehavior) {
        pushStbBehavior(stabilityBehavior);
    }

    private StabilityBehavior returnStabilityBehavior(int behaviorSlot) {
        if (behaviorSlot < 0 || behaviorSlot >= behaviorCounter) return null;
        return behavior[behaviorSlot];
    }

    public StabilityBehavior returnBehavior(int behaviorSlot) {
        return returnStabilityBehavior(behaviorSlot);
    }

    private StabilityBehavior popAndReturnStbBehavior() {
        if (behaviorCounter <= 0) return null;
        StabilityBehavior temp = behavior[--behaviorCounter];
        behavior[behaviorCounter] = null;
        return temp;
    }

    public StabilityBehavior popAndReturnBehavior() {
        return popAndReturnStbBehavior();
    }

    private void popStbBehavior() {
        if (behaviorCounter <= 0) return;
        behavior[--behaviorCounter] = null;
    }

    public void popBehavior() {
        popStbBehavior();
    }
}
