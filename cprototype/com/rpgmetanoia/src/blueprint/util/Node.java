package cprototype.com.rpgmetanoia.src.blueprint.util;

public interface Node<T>
{
    public T getPreviousNode();
    public T getNextNode();
    
    public void setPreviousNode(
    T previous);
    public void setNextNode(
    T next);
}
