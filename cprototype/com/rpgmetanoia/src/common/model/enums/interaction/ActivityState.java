package cprototype.com.rpgmetanoia.src.common.model.enums.interaction;

public enum ActivityState {
    IDLE(1),
    WORKING(2),

    UNUSED(3),
    USED(4),

    ACTIVE(5),
    INACTIVE(6),
    DORMANT(7);

    private final int state;

    ActivityState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}