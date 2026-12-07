package com.rpgmetanoia.src.blueprints.models.location.stability;

public interface IsHealthy {
    boolean isHealthy();
    int healthyLevel();
    void addHealthiness();
    void addHealthiness(int num);
    void reduceHealthiness();
    void reduceHealthiness(int num);
}
