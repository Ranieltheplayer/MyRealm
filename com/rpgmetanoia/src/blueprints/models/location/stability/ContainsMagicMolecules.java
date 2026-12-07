package com.rpgmetanoia.src.blueprints.models.location.stability;

public interface ContainsMagicMolecules {
    boolean hasMagicMolecules();
    int magicMoleculesLimit();
    void addMagicMolecules();
    void removeMagicMolecules();
}
