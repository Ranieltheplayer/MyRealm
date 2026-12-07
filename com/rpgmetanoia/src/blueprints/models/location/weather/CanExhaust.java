package com.rpgmetanoia.src.blueprints.models.location.weather;

import com.rpgmetanoia.src.models.Identity;

public interface CanExhaust {
    boolean canExhaust();
    boolean canExhaust(Identity anyID);
    boolean canExhaust(Identity[] groupOfIDs);
    int exhaustLimit();
    void exhaust();
    void exhaust(Identity anyID);
    void exhaust(Identity[] groupOfIDs);
    void exhaustThroughRequired();
}
