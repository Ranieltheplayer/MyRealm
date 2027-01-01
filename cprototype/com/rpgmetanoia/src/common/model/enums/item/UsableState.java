package cprototype.com.rpgmetanoia.src.common.model.enums.item;

public enum UsableState {
    UNPREPARED(1),
    PREPARED(2),
    USED(3);

    private final int state;

    UsableState(int state) {
        this.state = state;
    }

    public int getState() {
        return state;
    }
}