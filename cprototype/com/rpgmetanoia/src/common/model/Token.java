package cprototype.com.rpgmetanoia.src.common.model;

public class Token 
{
    private int uniqueID;
    
    public Token(int uniqueID) 
    {
        this.uniqueID = uniqueID;
    }
    
    public int getUniqueID() { return this.uniqueID; }
}