package com.rpgmetanoia.src.models.location.weath;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.location.Weather;

public class SevereThunderstorm extends Weather {

    public SevereThunderstorm(int behaviorCapacity) {
        super(behaviorCapacity);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }





}