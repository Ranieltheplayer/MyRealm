package com.rpgmetanoia.src.blueprints.models.behavior.functionality;

import com.rpgmetanoia.src.models.Identity;

public interface InstanceBased {
    void executionIfInstance(Identity instanceID);
    void onInstance(Identity instanceID);
    void duringInstance(Identity instanceID);
    void afterInstance(Identity instanceID);
}
