package cprototype.com.rpgmetanoia.src.common.model.enums.location;

public enum GateStates {
    OPEN(1),
    CLOSED(2),
    LIMITED(3),

    LOCKED(4),
    UNLOCKED(5);

    private final int state;

    GateStates(int state) {
        this.state = state;
    }

    public int getState() {
        return state;
    }
}