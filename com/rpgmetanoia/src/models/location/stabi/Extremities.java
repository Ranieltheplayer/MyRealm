package com.rpgmetanoia.src.models.location.stabi;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.behavior.StabilityBehavior;
import com.rpgmetanoia.src.common.models.submodels.location.Stability;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.location.commonblueprint.*;
import com.rpgmetanoia.src.blueprints.models.location.stability.*;

public class Extremities extends Stability {

    public Extremities(int behaviorCapacity) {
        super(behaviorCapacity);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }

    public void pushBeh(StabilityBehavior envBehavior) {
        pushBehavior(envBehavior);
    }
    public StabilityBehavior returnBeh(int behaviorSlot) {
        return returnBehavior(behaviorSlot);
    }
    public StabilityBehavior popAndReturnBeh() {
        return popAndReturnBehavior();
    }
    public void popBeh() {
        popBehavior();
    }
}