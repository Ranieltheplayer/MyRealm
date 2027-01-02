package cprototype.com.rpgmetanoia.src.common.model.enums.interaction;

public enum Availabilitystate {
    AVAILABLE(1),
    UNAVAILABLE(2),
    LIMITED(3);

    private final int state;

    Availabilitystate(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}