package cprototype.com.rpgmetanoia.src.common.util;

import java.io.Serializable;

import cprototype.com.rpgmetanoia.src.util.Gate;

public class Context<T> implements Serializable
{
    public static final long serialVersionUID = 1L;
    private T[] lines;

    @SuppressWarnings("unchecked")
    public Context(
        int numberOfSlots
    )
    {
        this.lines = (T[]) new Object[numberOfSlots];
    }

    public T[] getLines() { return this.lines; }

    public boolean[] addNewLine(T path)
    {
    return Gate.push(lines, path);
    }
    public T getLine(int slot)
    {
    return Gate.get(lines, slot);
    }
    public T removeAndGetLine()
    {
    return Gate.popAndReturn(lines);
    }
    public void removeLine()
    {
    Gate.pop(lines);
    }
}