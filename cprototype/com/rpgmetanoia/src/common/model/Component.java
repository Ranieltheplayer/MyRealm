package cprototype.com.rpgmetanoia.src.common.model;

import java.io.Serializable;

public class <T> Component implements Serializable 
{
    private static final long serialVersionUID = 1L;
    private T value;
    
    public Component(T value) 
    {
        this.value = value;
    }
    
    public <T> T getValue() { return this.value; }
}