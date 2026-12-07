package com.rpgmetanoia.src.blueprints.models.location.weather;

import com.rpgmetanoia.src.models.Identity;

public interface CanEmpower {
    boolean canEmpower();
    boolean canEmpower(Identity anyID);
    boolean canEmpower(Identity[] groupOfIDs);
    int empowerLimit();
    void empower();
    void empower(Identity anyID);
    void empower(Identity[] groupOfIDs);
    void empowerThroughRequired();
}
