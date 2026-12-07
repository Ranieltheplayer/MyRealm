package com.rpgmetanoia.src.common.models.submodels;

import com.rpgmetanoia.src.common.models.submodels.behavior.EntityBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Family {
    private final Identity identity = new Identity();
    private int behaviorCounter;
    private final EntityBehavior[] behavior;

    public Family() {
        this(10);
    }

    public Family(int behaviorCapacity) {
        behavior = new EntityBehavior[Math.max(0, behaviorCapacity)];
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

    public void pushBehavior(EntityBehavior EntityBehavior) {
        if (EntityBehavior != null && behaviorCounter < behavior.length) {
            behavior[behaviorCounter++] = EntityBehavior;
        }
    }

    public EntityBehavior returnBehavior(int slot) {
        if (slot < 0 || slot >= behaviorCounter) return null;
        return behavior[slot];
    }

    public EntityBehavior popAndReturnBehavior() {
        if (behaviorCounter <= 0) return null;
        EntityBehavior result = behavior[--behaviorCounter];
        behavior[behaviorCounter] = null;
        return result;
    }

    public void popBehavior() {
        if (behaviorCounter > 0) behavior[--behaviorCounter] = null;
    }
}