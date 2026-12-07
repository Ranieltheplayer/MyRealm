package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.common.models.submodels.behavior.MaterialBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Material {
    private final Identity identity = new Identity();
    private int behaviorCount;
    private final MaterialBehavior[] behavior;

    public Material() {
        this(0);
    }

    public Material(int behaviorCapacity) {
        behavior = new MaterialBehavior[Math.max(0, behaviorCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setID(id);
        identity.setName(name);
    }

    public void generateID(int id, String name) {
        generateIdentity(id, name);
    }

    private void pushMaterialBehavior(MaterialBehavior materialBehavior) {
        if (materialBehavior != null && behaviorCount < behavior.length) {
            behavior[behaviorCount++] = materialBehavior;
        }
    }

    public void pushBehavior(MaterialBehavior materialBehavior) {
        pushMaterialBehavior(materialBehavior);
    }

    public int getBehaviorCount() { return behaviorCount; }
    public Identity getIdentity() { return identity; }

    private MaterialBehavior returnMaterialBehavior(int slot) {
        if (slot < 0 || slot >= behaviorCount) return null;
        return behavior[slot];
    }

    public MaterialBehavior returnBehavior(int slot) {
        return returnMaterialBehavior(slot);
    }

    private MaterialBehavior popAndReturnMaterialBehavior() {
        if (behaviorCount <= 0) return null;
        MaterialBehavior temp = behavior[--behaviorCount];
        behavior[behaviorCount] = null;
        return temp;
    }

    public MaterialBehavior popAndReturnBehavior() {
        return popAndReturnMaterialBehavior();
    }

    private void popMaterialBehavior() {
        if (behaviorCount > 0) behavior[--behaviorCount] = null;
    }

    public void popBehavior() {
        popMaterialBehavior();
    }
}
