package com.rpgmetanoia.src.blueprints.models.location.weather;

import com.rpgmetanoia.src.models.Identity;

public interface AffectsSkills {
    boolean canAffectSkill();
    boolean canAffectSkill(Identity anyID);
    boolean canAffectSkills(Identity[] groupOfIDs);
    int effectLimit();
    void doEffect();
    void doEffectTo(Identity anyID);
    void doEffectTo(Identity[] groupOfIDs);
    void doEffectThroughRequired();
}
