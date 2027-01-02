package cprototype.com.rpgmetanoia.src.common.model.enums.token;

public enum ResponsibilityState {
    CURRENCY(1),
    TASKING(2),
    ASSIGNMENT(3),
    SYSTEM(4),
    NONE(5);

    private final int state;

    ResponsibilityState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}