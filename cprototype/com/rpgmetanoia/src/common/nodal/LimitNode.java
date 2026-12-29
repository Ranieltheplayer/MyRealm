package cprototype.com.rpgmetanoia.src.common.nodal;

import cprototype.com.rpgmetanoia.src.blueprint.util.Node;
import java.io.Serializable;

public class LimitNode<T> 
implements 
Serializable,
Node<LimitNode<T>>
{
    private static final long serialVersionUID = 1L;
    private T value;
    private int limitNum;
    private LimitNode<T> previous;
    private LimitNode<T> next;
    
    public LimitNode (
    T value,
    int limitNum)
    {
        this.value = value;
        this.limitNum = limitNum;
        this.previous = null;
        this.next = null;
    }
    
    public T getValue() { return this.value; }
    public int getLimitNum() { return this.limitNum; }
    @Override
    public LimitNode<T> getPreviousNode() { return this.previous; }
    @Override
    public LimitNode<T> getNextNode() { return this.next; }
    
    public void setValue(
    T value
    ) 
    {
        this.value = value;
    }
    public void setLimitNum(
    int limitNum
    )
    {
        this.limitNum = limitNum;
    }
    @Override
    public void setPreviousNode(
    LimitNode<T> previous)
    {
        this.previous = previous;
    }
    @Override
    public void setNextNode(
    LimitNode<T> next
    )
    {
        this.next = next;
    }
}