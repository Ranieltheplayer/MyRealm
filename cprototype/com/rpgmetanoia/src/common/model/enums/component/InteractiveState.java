package cprototype.com.rpgmetanoia.src.common.model.enums.component;

public enum InteractiveState {
    INTERACTIVE(1),
    NON_INTERACTIVE(2),

    LIMITED_INTERACTION(3),
    PUBLIC_INTERACTION(4),
    PRIVATE_INTERACTION(5);

    private final int state;

    InteractiveState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}