package com.rpgmetanoia.src.models.location.envi;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.behavior.types.EnvironmentBehavior;
import com.rpgmetanoia.src.common.models.submodels.location.Environment;

public class Mountainous extends Environment {

    public Mountainous(int behaviorCapacity) {
        super(behaviorCapacity);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }

    public void pushBehavior(EnvironmentBehavior envBehavior) {
        super.pushBehavior(envBehavior);
    }
    public EnvironmentBehavior returnBehavior(int behaviorSlot) {
        return super.returnBehavior(behaviorSlot);
    }
    public EnvironmentBehavior popAndReturnBehavior() {
        return super.popAndReturnBehavior();
    }
    public void popBehavior() {
        super.popBehavior();
    }
}