package cprototype.com.rpgmetanoia.src.common.model;

import java.util.UUID;
import java.io.Serializable;

public class Token implements Serializable
{
    private static final long serialVersionUID = 1L;
    private UUID uniqueID;
    
    public Token(UUID uniqueID) 
    {
        this.uniqueID = uniqueID;
    }
    
    public UUID getUniqueID() { return this.uniqueID; }
}