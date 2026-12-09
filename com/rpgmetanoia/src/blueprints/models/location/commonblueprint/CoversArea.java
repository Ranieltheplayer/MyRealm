package com.rpgmetanoia.src.blueprints.models.location.commonblueprint;

import com.rpgmetanoia.src.models.Identity;

public interface CoversArea {
    boolean isCoveringArea();
    boolean isInside(Identity anyId);
    boolean areInside(Identity[] anyIDs);
    double getCoverageArea();
    void setCoverage(double newCoverageArea);
    void modifyCoverage(double modifier);
}
