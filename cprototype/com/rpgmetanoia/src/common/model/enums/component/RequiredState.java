package cprototype.com.rpgmetanoia.src.common.model.enums.component;

public enum RequiredState  {
    REQUIRED(1),
    LIMITED_REQUIRED(2),
    NOT_REQUIRED(3);

    private final int state;

    RequiredState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}