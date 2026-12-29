package cprototype.com.rpgmetanoia.src.common.nodal;

import java.io.Serializable;
import cprototype.com.rpgmetanoia.src.blueprint.util.Node;
import cprototype.com.rpgmetanoia.src.blueprint.util.Request;

public class RequestNode 
implements 
Serializable,
Node<RequestNode>
{
    private static final long serialVersionUID = 1L;
    private Request request;
    private long priority;
    private RequestNode previous;
    private RequestNode next;
    
    public RequestNode(
    Request request,
    long priority)
    {
        this.request = request;
        this.priority = priority;
        this.previous = null;
        this.next = null;
    }
    
    public Request getRequest() { return this.request; }
    public long getPriority() { return this.priority; }
    @Override
    public RequestNode getPreviousNode() { return this.previous; }
    @Override
    public RequestNode getNextNode() { return this.next; }
    
    public void setRequest(
    Request request
    ) 
    {
        this.request = request;
    }
    public void setPriority(
    long priority
    )
    {
        this.priority = priority;
    }
    @Override
    public void setPreviousNode(
    RequestNode previous)
    {
        this.previous = previous;
    }
    @Override
    public void setNextNode(
    RequestNode next
    )
    {
        this.next = next;
    }
}