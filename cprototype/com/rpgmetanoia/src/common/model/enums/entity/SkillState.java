package cprototype.com.rpgmetanoia.src.common.model.enums.entity;

import cprotootype.com.rpgmetanoia.src.common.model.enums.StateEnum;

public enum SkillState implements StateEnum {
    IDLE(1),
    CHANTING(2),
    MANIFESTING(3),
    MATERIALIZING(4),
    EXECUTION(5),
    EXECUTED(6),
    COOLDOWN(7);

    private final int state;

    SkillState(int state) {
        this.state = state;
    }
    
    public int getState() {
        return state;
    }
}