package cprototype.com.rpgmetanoia.src.common.model.enums.entity;

import cprotootype.com.rpgmetanoia.src.common.model.enums.StateEnum;

public enum DefenseState implements StateEnum {
    IDLE(1),
    PREPARING(2),
    READY(3),
    NEXT(4),
    DEFENDING(5),
    DEFENDED(6),
    COOLDOWN(7);

    private final int state;

    DefenseState(int state) {
        this.state = state;
    }
    
    public int getState() {
        return state;
    }
}