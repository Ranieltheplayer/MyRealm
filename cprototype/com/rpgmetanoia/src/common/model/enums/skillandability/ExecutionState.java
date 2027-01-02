package cprototype.com.rpgmetanoia.src.common.model.enums.skillandability;

public enum ExecutionState {
    IDLE(1),
    PREPARED(2),
    NEXT(3),
    EXECUTING(4),
    OVERRIDDEN(5),
    FAILED(6),
    COMPLETED(7);

    private final int state;

    ExecutionState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}