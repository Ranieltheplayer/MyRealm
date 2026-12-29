package cprototype.com.rpgmetanoia.src.common.util;

import cprototype.com.rpgmetanoia.src.util.Gate;

public class InternalPath
{
    private String[] InternalPaths;

    public InternalPath(
        int numberOfInternalPaths
    )
    {
        this.InternalPaths = new String[numberOfInternalPaths];
    }

    public boolean[] addInternalPath(String path)
    {
    return Gate.push(InternalPaths, path);
    }
    public String getInternalPath(int slot)
    {
    return Gate.get(InternalPaths, slot);
    }
    public String removeAndGetInternalPath()
    {
    return Gate.popAndReturn(InternalPaths);
    }
    public void removeInternalPath()
    {
    Gate.pop(InternalPaths);
    }
}