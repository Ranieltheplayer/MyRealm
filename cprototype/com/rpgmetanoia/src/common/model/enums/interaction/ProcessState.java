package cprototype.com.rpgmetanoia.src.common.model.enums.interaction;

public enum ProcessState {
    NOT_STARTED(1),
    CHECKING(2),
    CLEARED(3),
    READY(4),
    IN_PROGRESS(5),
    COMPLETED(6),
    FAILED(7),
    ABORTED(8),
    SUCCESS(9),

    PAUSED(10),
    RESUMED(11);

    private final int state;

    ProcessState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}