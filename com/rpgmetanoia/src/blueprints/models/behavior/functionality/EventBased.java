package com.rpgmetanoia.src.blueprints.models.behavior.functionality;

import com.rpgmetanoia.src.models.Identity;

public interface EventBased {
    void onEvent(Identity eventId);
}
