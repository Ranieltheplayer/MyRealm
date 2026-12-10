package cprototype.com.rpgmetanoia.src.common.model;

public class Entity {
    private Identity identity;
    private Component[] stats;
    private Item[] inventory;
    private Interaction[] actions;
    
    private boolean resizable;
    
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
        this.resizable = false;
    }
    
    public Entity(
    int sharedID,
    int id,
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
        this.resizable = true;
    }

    private static <T> boolean[] push(T[] slots, T value) 
    {
        boolean[] result = {false, false};
        if (value == null) return result;
        
        for (int i = 0; i < slots.length; i++) 
        {
            if (slots[i] == null) {
                slots[i] = value;
                return new boolean[] {true, true};
            }
        }
        result[0] = true;
        return result;
    }

    private static <T> T popAndReturn(T[] slots) 
    {
        for (int i = slots.length - 1; i >= 0; i--)
        {
            if (slots[i] != null)
            {
                T value = slots[i];
                slots[i] = null;
                return value;
            }
        }
        return null;
    }
    
    private static <T> T get(T[] slots, int slot) 
    {
        if (slot < 0 || slot >= slots.length) return null;
        return slots[slot];
    }
    
    private static <T> void pop(T[] slots) 
    {
        for (int i = slots.length - 1; i >= 0; i--) 
        {
            if (slots[i] != null)
            {
                slots[i] = null;
                return;
            }
        }
    }
}