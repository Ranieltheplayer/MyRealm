package cprototype.com.rpgmetanoia.src.common.util;

public class InternalPath 
{
    private String playerCache = "/workspaces/MyRealm/cprototype/com/rpgmetanoia/database/player/datacache";
    private String playerDataStorage = "/workspaces/MyRealm/cprototype/com/rpgmetanoia/database/player/requireddata";

    private String modelPath = "/workspaces/MyRealm/cprototype/com/rpgmetanoia/database/game/model";
    private String othersPath = "/workspaces/MyRealm/cprototype/com/rpgmetanoia/database/game/others";

    public String getCachePath() { return this.playerCache; }
    public String getStoragePath() { return this.playerDataStorage; }
    public String getModelPath() { return this.modelPath; }
    public String getOthersPath() { return this.othersPath; }
}