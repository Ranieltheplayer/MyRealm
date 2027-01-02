package cprototype.com.rpgmetanoia.src.common.model.enums.item;

public enum ConsumableState {
    RAW(1),
    UNCONSUMABLE(1),

    PREPARED(2),
    COOKED(2),

    CONSUMED(3);

    private final int state;

    ConsumableState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}