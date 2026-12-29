package cprototype.com.rpgmetanoia.src.common.model;

import java.util.UUID;
import java.io.Serializable;
import cprototype.com.rpgmetanoia.src.util.Gate;

public class Location implements Serializable 
{
    private static final long serialVersionUID = 1L;
    Identity identity;

    Component<?>[] locationComponents;

    public Location(
    Identity identity,
    Component<?>[] locationComponents)
    {
    this.identity = identity;
    this.locationComponents = locationComponents;
    }

    public Location(
    UUID sharedID,
    UUID id,
    String name,
    int slots)
    {
    this.identity = new Identity(
    sharedID, id, name);
    this.locationComponents = new Component<?>[slots];
    }

    public UUID getSharedID() { return this.identity.getSharedID(); }
    public UUID getID() { return this.identity.getID(); }
    public String getName() { return this.identity.getName(); }

    public boolean[] addValueComponent(Component<?> value)
    {
    return Gate.push(locationComponents, value);
    }
    public Component<?> getValueComponent(int slot)
    {
    return Gate.get(locationComponents, slot);
    }
    public Component<?> removeAndGetValueComponent()
    {
    return Gate.popAndReturn(locationComponents);
    }
    public void removeComponent()
    {
    Gate.pop(locationComponents);
    }
}