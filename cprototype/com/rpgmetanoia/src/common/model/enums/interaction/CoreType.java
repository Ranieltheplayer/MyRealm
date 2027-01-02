package cprototype.com.rpgmetanoia.src.common.model.enums.interaction;

public enum CoreType {
    MAIN(1),
    SUB_MAIN(2),
    PRIMARY(3),
    SECONDARY(4),
    TERTIARY(5),
    AUXILIARY(6),
    SUPPORT(7),
    PASSIVE(8),
    ACTIVE(9),
    OPTIONAL(10);

    private final int state;

    CoreType(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}