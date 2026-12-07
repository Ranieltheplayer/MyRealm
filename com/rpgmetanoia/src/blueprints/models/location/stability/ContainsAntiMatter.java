package com.rpgmetanoia.src.blueprints.models.location.stability;

public interface ContainsAntiMatter {
    boolean hasAntiMatter();
    int antiMatterLimit();
    void addAntiMatter();
    void removeAntiMatter();
}
