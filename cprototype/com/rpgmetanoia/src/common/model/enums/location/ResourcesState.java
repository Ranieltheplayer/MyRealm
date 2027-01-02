package cprototype.com.rpgmetanoia.src.common.model.enums.location;

public enum ResourcesState {
    AVAILABLE(1),
    UNAVAILABLE(2),
    LIMITED(3);

    private final int state;

    ResourcesState(int state) {
        this.state = state;
    }

    public int getState() {
        return state;
    }
}