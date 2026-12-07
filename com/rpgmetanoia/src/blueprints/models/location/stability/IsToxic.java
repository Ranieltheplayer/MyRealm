package com.rpgmetanoia.src.blueprints.models.location.stability;

public interface IsToxic {
    boolean isToxic();
    int toxicityLevel();
    void addToxicity();
    void addToxicity(int num);
    void reduceToxicity();
    void reduceToxicity(int num);
}
