package cprototype.com.rpgmetanoia.src.common.model;

import java.util.UUID;
import java.io.Serializable;

public class Identity implements Serializable 
{
    private static final long serialVersionUID = 1L;
    
    private UUID sharedID;
    private UUID id;
    private String name;
    
    public Identity(
    UUID sharedID,
    UUID id,
    String name) 
    {
        this.sharedID = sharedID;
        this.id = id;
        this.name = name;
    }
    
    public UUID getSharedID() { return this.sharedID; }
    public UUID getID() { return this.id; }
    public String getName() { return this.name; }
    
    public void setName(String name) { this.name = name; }
}