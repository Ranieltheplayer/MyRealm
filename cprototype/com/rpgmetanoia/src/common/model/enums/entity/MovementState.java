package cprototype.com.rpgmetanoia.src.common.model.enums.entity;

import cprotootype.com.rpgmetanoia.src.common.model.enums.StateEnum;

public enum MovementState {
    STATIONARY(1),
    
    CRAWLING(2),
    WALKING(3),
    RUNNING(4),
    SPRINTING(5),

    ONTRANSPORTATION(6),

    FLYING(7),
    SWIMMING(8),
    SLIDING(9),
    CLIMBING(10),
    JUMPING(11);

    private final int state;

    MovementState(int state) {
        this.state = state;
    }
    
    public int getState() {
        return state;
    }
}