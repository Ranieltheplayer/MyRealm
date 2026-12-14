package cprototype.com.rpgmetanoia.src.common.util;

import java.io.Serializable;

public class Context implements Serializable
{
    private static final long serialVersionUID = 1L;
    private String[] lines;

    public Context(
        int numberOfSlots
    )
    {
        this.lines = new String[numberOfSlots];
    }

    public String[] getLines() { return this.lines; }

    public boolean[] addNewLine(String path)
    {
    return Gate.push(lines, path);
    }
    public String getLine(int slot)
    {
    return Gate.get(lines, slot);
    }
    public String removeAndGetLine()
    {
    return Gate.popAndReturn(lines);
    }
    public void removeLine()
    {
    Gate.pop(lines);
    }
}