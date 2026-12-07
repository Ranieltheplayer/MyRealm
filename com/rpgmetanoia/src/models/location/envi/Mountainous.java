package com.rpgmetanoia.src.models.location.envi;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.behavior.EnvironmentBehavior;
import com.rpgmetanoia.src.common.models.submodels.location.Environment;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.location.commonblueprint.*;
import com.rpgmetanoia.src.blueprints.models.location.environment.*;

public class Mountainous extends Environment {

    public Mountainous(int behaviorCapacity) {
        super(behaviorCapacity);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }

    public void pushBeh(EnvironmentBehavior envBehavior) {
        pushBehavior(envBehavior);
    }
    public EnvironmentBehavior returnBeh(int behaviorSlot) {
        return returnBehavior(behaviorSlot);
    }
    public EnvironmentBehavior popAndReturnBeh() {
        return popAndReturnBehavior();
    }
    public void popBeh() {
        popBehavior();
    }
}