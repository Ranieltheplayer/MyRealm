package cprototype.com.rpgmetanoia.src.common.model.enums.entity;

public enum StateEnum {
    IDLE(1),
    PREPARING(2),
    READY(3),
    NEXT(4),
    EVENTEXECUTION(5),
    EVENTFINISHED(6),
    COOLDOWN(7);

    private final int state;

    StateEnum(int state) {
        this.state = state;
    }

    public int getState() {
        return state;
    }
} 