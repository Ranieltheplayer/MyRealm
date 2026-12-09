package com.rpgmetanoia.src.models.location.stabi;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.behavior.types.StabilityBehavior;
import com.rpgmetanoia.src.common.models.submodels.location.Stability;

public class Unhabitable extends Stability {

    public Unhabitable(int behaviorCapacity) {
        super(behaviorCapacity);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }

    public void pushBehavior(StabilityBehavior envBehavior) {
        super.pushBehavior(envBehavior);
    }
    public StabilityBehavior returnBehavior(int behaviorSlot) {
        return super.returnBehavior(behaviorSlot);
    }
    public StabilityBehavior popAndReturnBehavior() {
        return super.popAndReturnBehavior();
    }
    public void popBehavior() {
        super.popBehavior();
    }
}