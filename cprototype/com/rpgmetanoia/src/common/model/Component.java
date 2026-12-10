package cprototype.com.rpgmetanoia.src.common.model;

import java.io.Serializable;

public class Component implements Serializable 
{
    private static final long serialVersionUID = 1L;
    private int value;
    
    public Component(int value) 
    {
        this.value = value;
    }
    
    public int getValue() { return this.value; }
}