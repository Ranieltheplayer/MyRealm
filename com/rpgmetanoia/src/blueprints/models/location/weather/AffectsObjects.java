package com.rpgmetanoia.src.blueprints.models.location.weather;

import com.rpgmetanoia.src.models.Identity;

public interface AffectsObjects {
    boolean canAffectObject();
    boolean canAffectObject(Identity anyID);
    boolean canAffectObjects(Identity[] groupOfIDs);
    int effectLimit();
    void doEffect();
    void doEffectTo(Identity anyID);
    void doEffectTo(Identity[] groupOfIDs);
    void doEffectThroughRequired();
}
