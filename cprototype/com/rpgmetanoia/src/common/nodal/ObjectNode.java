package cprototype.com.rpgmetanoia.src.common.nodal;

import cprototype.com.rpgmetanoia.src.blueprint.util.Node;
import java.io.Serializable;

public class ObjectNode<T> 
implements 
Serializable,
Node<ObjectNode<T>>
{
    private static final long serialVersionUID = 1L;
    private T object;
    private int rarity;
    private int quantity;
    private ObjectNode<T> previous;
    private ObjectNode<T> next;
    
    public ObjectNode(
    T obj,
    int rarity,
    int quantity)
    {
        this.object = obj;
        this.rarity = rarity;
        this.quantity = quantity;
        this.previous = null;
        this.next = null;
    }
    
    public T getObject() { return this.object; }
    public int getRarity() { return this.rarity; }
    public int getQuantity() { return this.quantity; }
    @Override
    public ObjectNode<T> getPreviousNode() { return this.previous; }
    @Override
    public ObjectNode<T> getNextNode() { return this.next; }
    
    public void setObject(
    T object
    ) 
    {
        this.object = object;
    }
    public void setRarity(
    int rarity
    )
    {
        this.rarity = rarity;
    }
    public void setQuantity(
    int quantity)
    {
        this.quantity = quantity;
    }
    @Override
    public void setPreviousNode(
    ObjectNode<T> previous)
    {
        this.previous = previous;
    }
    @Override
    public void setNextNode(
    ObjectNode<T> next
    )
    {
        this.next = next;
    }   
}