package cprototype.com.rpgmetanoia.src.common.nodal;

import cprototype.com.rpgmetanoia.src.blueprint.util.Node;
import java.io.Serializable;

public class ThreadNode 
implements 
Serializable,
Node<ThreadNode>
{
    private static final long serialVersionUID = 1L;
    private transient Thread thread;
    private long priority;
    private ThreadNode previous;
    private ThreadNode next;
    
    public ThreadNode(
    Thread thread,
    long priority)
    {
        this.thread = thread;
        this.priority = priority;
        this.previous = null;
        this.next = null;
    }
    
    public Thread getThread() { return this.thread; }
    public long getPriority() { return this.priority; }
    @Override
    public ThreadNode getPreviousNode() { return this.previous; }
    @Override
    public ThreadNode getNextNode() { return this.next; }
    
    public void setThread(
    Thread thread
    ) 
    {
        this.thread = thread;
    }
    public void setPriority(
    long priority
    )
    {
        this.priority = priority;
    }
    @Override
    public void setPreviousNode(
    ThreadNode previous)
    {
        this.previous = null;
    }
    @Override
    public void setNextNode(
    ThreadNode next
    )
    {
        this.next = next;
    }
}