package cprototype.com.rpgmetanoia.src.common.model;

import java.util.UUID;
import java.io.Serializable;
import cprototype.com.rpgmetanoia.src.util.Gate;

public class Entity implements Serializable 
{
    private static final long serialVersionUID = 1L;

    private Identity identity;

    private Component[] stats;
    private Item[] inventory;
    private Interaction[] actions;
    
    public Entity(
    Identity identity,
    Component[] stats,
    Item[] inventory,
    Interaction[] actions)
    {
        this.identity = identity;
        this.stats = stats;
        this.inventory = inventory;
        this.actions = actions;
    }
    
    public Entity(
    UUID sharedID,
    UUID id,
    String name,
    int componentSlots,
    int inventorySlots,
    int actionSlots) 
    {
        this.identity = new Identity(
        sharedID, 
        id, 
        name);
        this.stats = new Component[componentSlots];
        this.inventory = new Item[inventorySlots];
        this.actions = new Interaction[actionSlots];
    }

    public boolean[] addStat(Component stat)
    {
        return Gate.push(stats, stat);
    }
    public Component removeAndGetStat() 
    {
        return Gate.popAndReturn(stats);
    }
    public Component getStat(int slot)
    {
        return Gate.get(stats, slot);
    }
    public void removeStat()
    {
        Gate.pop(stats);
    }

    public boolean[] addItem(Item item)
    {
        return Gate.push(inventory, item);
    }
    public Item removeAndGetItem() 
    {
        return Gate.popAndReturn(inventory);
    }
    public Item getItem(int slot)
    {
        return Gate.get(inventory, slot);
    }
    public void removeItem()
    {
        Gate.pop(inventory);
    }

    public boolean[] addAction(Interaction action)
    {
        return Gate.push(actions, action);
    }
    public Interaction removeAndGetAction() 
    {
        return Gate.popAndReturn(actions);
    }
    public Interaction getAction(int slot)
    {
        return Gate.get(actions, slot);
    }
    public void removeAction()
    {
        Gate.pop(actions);
    }
}