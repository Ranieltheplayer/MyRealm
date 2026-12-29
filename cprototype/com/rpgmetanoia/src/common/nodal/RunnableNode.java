package cprototype.com.rpgmetanoia.src.common.nodal;

import cprototype.com.rpgmetanoia.src.blueprint.util.Node;
import java.io.Serializable;

public class RunnableNode 
implements 
Serializable,
Node<RunnableNode>
{
    private static final long serialVersionUID = 1L;
    private transient Runnable runnable;
    private long priority;
    private RunnableNode previous;
    private RunnableNode next;
    
    public RunnableNode(
    Runnable runnable,
    long priority
    )
    {
        this.runnable = runnable;
        this.priority = priority;
        this.previous = null;
        this.next = null;
    }
    
    public Runnable getRunnable() { return this.runnable; }
    public long getPriority() { return this.priority; }
    @Override
    public RunnableNode getPreviousNode() { return this.previous; }
    @Override
    public RunnableNode getNextNode() { return this.next; }
    
    public void setRunnable(
    Runnable runnable
    ) 
    {
        this.runnable = runnable;
    }
    public void setPriority(
    long priority
    )
    {
        this.priority = priority;
    }
    @Override
    public void setPreviousNode(
    RunnableNode previous
    )
    {
        this.previous = previous;
    }
    @Override
    public void setNextNode(
    RunnableNode next
    )
    {
        this.next = next;
    }
}