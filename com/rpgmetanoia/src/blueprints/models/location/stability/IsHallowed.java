package com.rpgmetanoia.src.blueprints.models.location.stability;

public interface IsHallowed {
    boolean isHallowed();
    int hallowLevel();
    void addHallowness();
    void addHallowness(int num);
    void reduceHallowness();
    void reduceHallowness(int num);
}
