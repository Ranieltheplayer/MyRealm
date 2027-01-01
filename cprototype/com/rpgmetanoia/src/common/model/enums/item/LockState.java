package cprototype.com.rpgmetanoia.src.common.model.enums.item;

public enum LockState {
    LOCKED(1),
    UNLOCKED(2),
    BOOTSTRAPPED(3);

    private final int state;

    LockState(int state)
    {
        this.state = state;
    }
    public int getState() 
    {
        return state;
    }
}