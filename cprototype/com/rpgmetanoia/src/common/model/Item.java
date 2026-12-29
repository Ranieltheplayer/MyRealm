package cprototype.com.rpgmetanoia.src.common.model;

import java.util.UUID;
import java.io.Serializable;
import cprototype.com.rpgmetanoia.src.util.Gate;
import cprototype.com.rpgmetanoia.src.common.model.Identity;

public class Item implements Serializable 
{
    private static final long serialVersionUID = 1L;
    Identity identity;
    Component<?>[] values;

    public Item(
    Identity identity,
    Component<?>[] values)
    {
    this.identity = identity;
    this.values = values;
    }

    public Item(
    UUID sharedID,
    UUID id,
    String name,
    int slots)
    {
    this.identity = new Identity(
    sharedID, id, name);
    this.values = new Component<?>[slots];
    }

    public UUID getSharedID() { return this.identity.getSharedID(); }
    public UUID getID() { return this.identity.getID(); }
    public String getName() { return this.identity.getName(); }

    public boolean[] addValueComponent(Component<?> value)
    {
    return Gate.push(values, value);
    }
    public Component<?> getValueComponent(int slot)
    {
    return Gate.get(values, slot);
    }
    public Component<?> removeAndGetValueComponent()
    {
    return Gate.popAndReturn(values);
    }
    public void removeComponent()
    {
    Gate.pop(values);
    }
}