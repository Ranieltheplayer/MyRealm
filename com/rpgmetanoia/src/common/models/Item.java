package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.common.models.submodels.behavior.ItemBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Item {
    private final Identity identity = new Identity();
    private int behaviorCounter;
    private final ItemBehavior[] behavior;

    public Item() {
        this(0);
    }

    public Item(int behaviorCapacity) {
        behavior = new ItemBehavior[Math.max(0, behaviorCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setID(id);
        identity.setName(name);
    }

    public void generateID(int id, String name) {
        generateIdentity(id, name);
    }

    private void pushItemBehavior(ItemBehavior itemBehavior) {
        if (itemBehavior != null && behaviorCounter < behavior.length) {
            behavior[behaviorCounter++] = itemBehavior;
        }
    }

    public void pushBehavior(ItemBehavior itemBehavior) {
        pushItemBehavior(itemBehavior);
    }

    public int getBehaviorCount() { return behaviorCounter; }
    public Identity getIdentity() { return identity; }

    private ItemBehavior returnItemBehavior(int slot) {
        if (slot < 0 || slot >= behaviorCounter) return null;
        return behavior[slot];
    }

    public ItemBehavior returnBehavior(int slot) {
        return returnItemBehavior(slot);
    }

    private ItemBehavior popAndReturnItemBehavior() {
        if (behaviorCounter <= 0) return null;
        ItemBehavior temp = behavior[--behaviorCounter];
        behavior[behaviorCounter] = null;
        return temp;
    }

    public ItemBehavior popAndReturnBehavior() {
        return popAndReturnItemBehavior();
    }

    private void popItemBehavior() {
        if (behaviorCounter > 0) behavior[--behaviorCounter] = null;
    }

    public void popBehavior() {
        popItemBehavior();
    }
}
