package com.rpgmetanoia.src.blueprints.models.equipment;

import com.rpgmetanoia.src.models.Identity;

public interface Breakable {
    void breakEquipment(Runnable breakMethod);
}
