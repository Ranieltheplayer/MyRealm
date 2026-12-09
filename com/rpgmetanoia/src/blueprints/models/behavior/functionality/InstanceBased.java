package com.rpgmetanoia.src.blueprints.models.behavior.functionality;

import com.rpgmetanoia.src.models.Identity;

public interface InstanceBased {
    void executionIfInstance(Identity instanceId);
    void onInstance(Identity instanceId);
    void duringInstance(Identity instanceId);
    void afterInstance(Identity instanceId);
}
