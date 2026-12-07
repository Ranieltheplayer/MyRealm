package com.rpgmetanoia.src.blueprints.models.equipment;

import com.rpgmetanoia.src.common.models.Equipment;

public interface Obtainable {
    Equipment obtain();
    Equipment obtain(Runnable obtainMethod);
}
