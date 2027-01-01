package cprototype.com.rpgmetanoia.src.common.model.enums.item;

public enum EquipmentUseState {
    IDLE(1),
    PREPARED(2),
    READY(3),
    BEINGUSED(4),
    COOLDOWN(5);


    private final int state;

    EquipmentUseState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}