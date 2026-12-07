package com.rpgmetanoia.src.blueprints.models.equipment;

import com.rpgmetanoia.src.models.Identity;

public interface Discardable {
    void discard(Runnable discardMethod);
}
