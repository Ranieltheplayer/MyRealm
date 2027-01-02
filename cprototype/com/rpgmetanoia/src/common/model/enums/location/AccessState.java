package cprototype.com.rpgmetanoia.src.common.model.enums.location;

public enum AccessState {
    ACCESSABLE(1),
    UNACCESSABLE(2),

    TEMPORARY_ACCESSABLE(3),
    TEMPORARY_UNACCESSABLE(4),
    
    LIMITED_ACCESS(5);

    private final int state;

    AccessState(int state) {
        this.state = state;
    }
    public int getState() {
        return state;
    }
}