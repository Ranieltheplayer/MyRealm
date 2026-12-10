package cprototype.com.rpgmetanoia.src.common.model;

import java.io.Serializable;

public class Token implements Serializable
{
    private static final long serialVersionUID = 1L;
    private int uniqueID;
    
    public Token(int uniqueID) 
    {
        this.uniqueID = uniqueID;
    }
    
    public int getUniqueID() { return this.uniqueID; }
}