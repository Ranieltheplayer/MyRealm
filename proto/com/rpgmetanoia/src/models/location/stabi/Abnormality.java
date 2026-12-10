package com.rpgmetanoia.src.models.location.stabi;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.location.Stability;

public class Abnormality extends Stability {

    public Abnormality(int behaviorCapacity) {
        super(behaviorCapacity);
    }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }





}