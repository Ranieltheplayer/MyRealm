package cprototype.com.rpgmetanoia.src.common.model.enums.location;

public enum DangerState {
    SAFE(100),
    SLIGHTLY_DANGEROUS(70),
    DANGEROUS(40),
    VERY_DANGEROUS(10),
    DEADLY(0);

    private final int state;

    DangerState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}