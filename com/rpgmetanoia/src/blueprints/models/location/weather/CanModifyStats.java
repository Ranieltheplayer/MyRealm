package com.rpgmetanoia.src.blueprints.models.location.weather;

import com.rpgmetanoia.src.models.Identity;

public interface CanModifyStats {
    boolean canModifyStats();
    boolean canModifyStats(Identity anyID);
    boolean canModifyStats(Identity[] groupOfIDs);
    int modifyStatsLimit();
    void modifyStats();
    void modifyStats(Identity anyID);
    void modifyStats(Identity[] groupOfIDs);
    void modifyStatsThroughRequired();
}
