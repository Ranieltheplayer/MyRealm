package com.rpgmetanoia.src.blueprints.models.location.environment;

import com.rpgmetanoia.src.models.Identity;

public interface AllowsOriginSkills {
    boolean allowsOriginSkill();
    boolean allowsOriginSkill(Identity anyID);
    boolean allowsOriginSkill(Identity[] groupOfID);
    int originSkillLimit();
    void allowOriginSkill();
    void allowOriginSkill(Identity anyID);
    void allowOriginSkill(Identity[] groupOfID);
    void allowOriginSkillThroughRequired();
}
