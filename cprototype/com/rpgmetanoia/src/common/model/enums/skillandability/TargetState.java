package cprototype.com.rpgmetanoia.src.common.model.enums.skillandability;

public enum TargetState {
    NO_TARGET(1),

    TARGET_SELECTION(2),
    TARGET_SELECTED(3),
    TARGET_CONFIRMED(4),

    TARGET_FINDING(5),
    TARGET_FOUND(6),
    TARGET_LOST(7),

    TARGET_CHASING(8),

    TARGET_REACHED(9),
    TARGET_OUT_OF_RANGE(10),
    TARGET_UNREACHABLE(11),
    
    TARGET_BLOCKED(12),
    TARGET_DESTROYED(13),
    TARGET_ESCAPED(14);

    private final int state;

    TargetState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}