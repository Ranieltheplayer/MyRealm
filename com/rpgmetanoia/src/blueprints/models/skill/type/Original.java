package com.rpgmetanoia.src.blueprints.models.skill.type;

import com.rpgmetanoia.src.common.models.Skill;

public interface Original {
    Skill createDerivation();
    void manageDerivation();
}
