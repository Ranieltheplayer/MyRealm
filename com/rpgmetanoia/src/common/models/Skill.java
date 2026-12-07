package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.common.models.submodels.behavior.SkillBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Skill {
    private final Identity identity = new Identity();
    private int behaviorCount;
    private final SkillBehavior[] behavior;

    public Skill() {
        this(0);
    }

    public Skill(int behaviorCapacity) {
        behavior = new SkillBehavior[Math.max(0, behaviorCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setID(id);
        identity.setName(name);
    }

    public void generateID(int id, String name) {
        generateIdentity(id, name);
    }

    public Identity getIdentity() { return identity; }
    public int getBehaviorCount() { return behaviorCount; }

    private void pushSkillBehavior(SkillBehavior skillBehavior) {
        if (skillBehavior == null || behaviorCount >= behavior.length) return;
        behavior[behaviorCount++] = skillBehavior;
    }

    public void pushBehavior(SkillBehavior skillBehavior) {
        pushSkillBehavior(skillBehavior);
    }

    private SkillBehavior returnSkillBehavior(int slot) {
        if (slot < 0 || slot >= behaviorCount) return null;
        return behavior[slot];
    }

    public SkillBehavior returnBehavior(int slot) {
        return returnSkillBehavior(slot);
    }

    private SkillBehavior popAndReturnSkillBehavior() {
        if (behaviorCount <= 0) return null;
        SkillBehavior temp = behavior[--behaviorCount];
        behavior[behaviorCount] = null;
        return temp;
    }

    public SkillBehavior popAndReturnBehavior() {
        return popAndReturnSkillBehavior();
    }

    private void popSkillBehavior() {
        if (behaviorCount <= 0) return;
        behavior[--behaviorCount] = null;
    }

    public void popBehavior() {
        popSkillBehavior();
    }
}
