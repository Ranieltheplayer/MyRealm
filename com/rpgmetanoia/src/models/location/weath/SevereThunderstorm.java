package com.rpgmetanoia.src.models.location.weath;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.behavior.WeatherBehavior;
import com.rpgmetanoia.src.common.models.submodels.location.Weather;
import com.rpgmetanoia.src.common.models.*;
import com.rpgmetanoia.src.blueprints.models.location.commonblueprint.*;
import com.rpgmetanoia.src.blueprints.models.location.weather.*;

public class SevereThunderstorm extends Weather {

    public SevereThunderstorm(int behaviorCapacity) {
        super(behaviorCapacity);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }

    public void pushBeh(WeatherBehavior envBehavior) {
        pushBehavior(envBehavior);
    }
    public WeatherBehavior returnBeh(int behaviorSlot) {
        return returnBehavior(behaviorSlot);
    }
    public WeatherBehavior popAndReturnBeh() {
        return popAndReturnBehavior();
    }
    public void popBeh() {
        popBehavior();
    }
}