package cprototype.com.rpgmetanoia.src.common.model;

import java.io.Serializable;
import cprototype.com.rpgmetanoia.src.common.model.Identity;

public class Interaction implements Serializable 
{
    private static final long serialVersionUID = 1L;
    Identity identity;
    Component[] behaviors;

    public Interaction(
    Identity identity,
    Component[] behaviors)
    {
    this.identity = identity;
    this.behaviors = behaviors;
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
    this.behaviors = new Components[slots];
    }

    public int getSharedID() { return this.identity.getSharedID(); }
    public int getID() { return this.identity.getID(); }
    public String getName() { return this.identity.getName(); }
 
    public boolean[] addBehavior(Component behavior)
    {
    return Gate.push(behaviors, behavior);
    }
    public Component getBehavior(int slot)
    {
    Gate.return(behaviors, slot);
    }
    public Component removeAndGetBehavior
    {
    Gate.popAndReturn(behaviors);
    }
    public void removeBehavior()
    {
    Gate.pop(behaviors);
    }
}