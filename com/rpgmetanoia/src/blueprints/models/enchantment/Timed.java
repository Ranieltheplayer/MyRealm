package com.rpgmetanoia.src.blueprints.models.enchantment;

public interface Timed {
    void setTime();
    void setTime(float deltaTime);
    void startTime();
    void startTime(float deltaTime);
    void modifyTime();
    void modifyTime(float deltaTime);
    void forceEndTime();
    void forceEndTime(float deltaTime);
}
