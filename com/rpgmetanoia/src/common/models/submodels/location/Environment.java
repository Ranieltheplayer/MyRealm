package com.rpgmetanoia.src.common.models.submodels.location;

import com.rpgmetanoia.src.common.models.submodels.behavior.EnvironmentBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Environment {
    private final Identity identity = new Identity();
    private int behaviorCounter;
    private final EnvironmentBehavior[] behavior;

    public Environment() {
        this(0);
    }

    public Environment(int behaviorCapacity) {
        behavior = new EnvironmentBehavior[Math.max(0, behaviorCapacity)];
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

    private void pushEnvBehavior(EnvironmentBehavior envBehavior) {
        if (envBehavior == null || behaviorCounter >= behavior.length) return;
        behavior[behaviorCounter++] = envBehavior;
    }

    public void pushBehavior(EnvironmentBehavior envBehavior) {
        pushEnvBehavior(envBehavior);
    }

    private EnvironmentBehavior returnEnvBehavior(int behaviorSlot) {
        if (behaviorSlot < 0 || behaviorSlot >= behaviorCounter) return null;
        return behavior[behaviorSlot];
    }

    public EnvironmentBehavior returnBehavior(int behaviorSlot) {
        return returnEnvBehavior(behaviorSlot);
    }

    private EnvironmentBehavior popAndReturnEnvBehavior() {
        if (behaviorCounter <= 0) return null;
        EnvironmentBehavior temp = behavior[--behaviorCounter];
        behavior[behaviorCounter] = null;
        return temp;
    }

    public EnvironmentBehavior popAndReturnBehavior() {
        return popAndReturnEnvBehavior();
    }

    private void popEnvBehavior() {
        if (behaviorCounter <= 0) return;
        behavior[--behaviorCounter] = null;
    }

    public void popBehavior() {
        popEnvBehavior();
    }
}
