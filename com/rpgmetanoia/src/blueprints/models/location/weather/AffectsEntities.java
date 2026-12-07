package com.rpgmetanoia.src.blueprints.models.location.weather;

import com.rpgmetanoia.src.models.Identity;

public interface AffectsEntities {
    boolean canAffectEntity();
    boolean canAffectEntity(Identity anyID);
    boolean canAffectEntities(Identity[] groupOfIDs);
    int effectLimit();
    void doEffect();
    void doEffectTo(Identity anyID);
    void doEffectTo(Identity[] groupOfIDs);
    void doEffectThroughRequired();
}
