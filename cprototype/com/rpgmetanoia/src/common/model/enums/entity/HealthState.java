package cprototype.com.rpgmetanoia.src.common.model.enums.entity;

import cprotootype.com.rpgmetanoia.src.common.model.enums.StateEnum;

public enum HealthState {
    HEALTHY(100.00),
    SCRATCHED(80.00),
    DAMAGED(60.00),
    WOUNDED(40.00),
    CRITICAL(20.00),
    DYING(10.00),
    FAILING(5.00),
    DEAD(0.00);

    private final double state;

    HealthState(double state) {
        this.state = state;
    }
    
    public double getState() {
        return state;
    }
}