package cprototype.com.rpgmetanoia.src.common.model;

import java.io.Serializable;
import cprototype.com.rpgmetanoia.src.common.model.Identity;

public class Interaction implements Serializable 
{
    private static final long serialVersionUID = 1L;
    Identity identity;
    Component[] neededComponents;

    public Interaction(
    Identity identity,
    Component[] neededComponents)
    {
    this.identity = identity;
    this.neededComponents = neededComponents;
    }
.   
    public Interaction(
    int sharedID,
    int id,
    String name,
    int slots)
    {
    this.identity = new Identity(
    sharedID, id, name);
    this.neededComponents = new Components(slots);
    }

    public int getSharedID() { return this.identity.getSharedID(); }
    public int getID() { return this.identity.getID(); }
    public String getName() { return this.identity.getName(); }
 
    public void addNeededComponent(Component needed)
    {
    Gate.push(neededComponents, needed);
    }
    public Component getNeededComponent(int slot)
    {
    Gate.return(neededComponents, slot);
    }
    public Component removeAndGetNeededComponent()
    {
    Gate.popAndReturn(neededComponents);
    }
    public void removeComponent()
    {
    Gate.pop(neededComponents);
    }
}