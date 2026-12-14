package cprototype.com.rpgmetanoia.src.common.model;

import java.io.Serializable;

public class Component<T> implements Serializable 
{
    private static final long serialVersionUID = 1L;
    private T value;
    
    public Component(T value) 
    {
        this.value = value;
    }
    
    public T getValue() { return this.value; }
}