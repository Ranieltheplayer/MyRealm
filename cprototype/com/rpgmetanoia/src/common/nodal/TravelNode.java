package cprototype.com.rpgmetanoia.src.common.nodal;

import java.io.Serializable;
import cprototype.com.rpgmetanoia.src.blueprint.util.Node;
import cprototype.com.rpgmetanoia.src.common.model.Location;

public class TravelNode 
implements 
Serializable,
Node<TravelNode>
{
    private static final long serialVersionUID = 1L;
    private Location location;
    private int tierNum;
    private TravelNode previous;
    private TravelNode next;
    
    public TravelNode (
    Location location,
    int TravelNum)
    {
        this.location = location;
        this.tierNum = TravelNum;
        this.previous = null;
        this.next = null;
    }
    
    public Location getValue() { return this.location; }
    public int getTierNum() { return this.tierNum; }
    @Override
    public TravelNode getPreviousNode() { return this.previous; }
    @Override
    public TravelNode getNextNode() { return this.next; }
    
    public void setValue(
    Location location
    ) 
    {
        this.location = location;
    }
    public void setTierNum(
    int tierNum
    )
    {
        this.tierNum = tierNum;
    }
    @Override
    public void setPreviousNode(
    TravelNode previous)
    {
        this.previous = previous;
    }
    @Override
    public void setNextNode(
    TravelNode next
    )
    {
        this.next = next;
    }
}