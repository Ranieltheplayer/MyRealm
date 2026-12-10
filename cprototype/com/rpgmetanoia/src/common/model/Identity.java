package cprototype.com.rpgmetanoia.src.common.model;

import java.io.Serializable;

public class Identity implements Serializable 
{
    private static final long serialVersionUID = 1L;
    
    private int sharedID;
    private int id;
    private String name;
    
    public Identity(
    int sharedID,
    int id,
    String name) 
    {
        this.sharedID = sharedID;
        this.id = id;
        this.name = name;
    }
    
    public int getSharedID() { return this.sharedID; }
    public int getID() { return this.id; }
    public String getName() { return this.name; }
    
    public void setName(String name) { this.name = name; }
}