package cprototype.com.rpgmetanoia.src.common.model.enums.skillandability;

public enum ExistenceState {
    FULLY_EXISTENT(100),
    SLIGHTLY_EXISTENT(75),
    SLIGHTLY_NON_EXISTENT(50),
    NEARLY_NON_EXISTENT(25),
    VANISHED(0);

    private final int state;

    ExistenceState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}