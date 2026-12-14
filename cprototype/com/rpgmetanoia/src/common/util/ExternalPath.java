package cprototype.com.rpgmetanoia.src.common.util;

import cprototype.com.rpgmetanoia.src.util.Gate;

public class ExternalPath
{
    private String[] externalPaths;

    public ExternalPath(
        int numberOfExternalPaths
    )
    {
        this.externalPaths = new String[numberOfExternalPaths];
    }

    public boolean[] addExternalPath(String path)
    {
    return Gate.push(externalPaths, path);
    }
    public String getExternalPath(int slot)
    {
    return Gate.get(externalPaths, slot);
    }
    public String removeAndGetExternalPath()
    {
    return Gate.popAndReturn(externalPaths);
    }
    public void removeExternalPath()
    {
    Gate.pop(externalPaths);
    }
}