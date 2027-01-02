package cprototype.com.rpgmetanoia.src.common.model.enums.skillandability;

public enum StabilityState {
    STABLE(100),
    SLIGHTLY_STABLE(70),

    SLIGHTLY_UNSTABLE(40),
    UNSTABLE(10),
    
    COLLAPSING(0);

    private final int state;

    StabilityState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}