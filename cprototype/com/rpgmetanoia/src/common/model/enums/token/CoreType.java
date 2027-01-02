package cprototype.com.rpgmetanoia.src.common.model.enums.token;

public enum CoreType {
    MAIN(1),
    SUB_MAIN(2),
    SUB(3),
    SUPPORTING(4),
    AUXILIARY(5);

    private final int state;

    CoreType(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}