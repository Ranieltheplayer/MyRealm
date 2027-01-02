package cprototype.com.rpgmetanoia.src.common.model.enums.skillandability;

public enum ManifestationState {
    NONEXISTENT(1),
    VISUALIZING(2),
    GATHERING(3),
    COLLAPSING(4),
    MATERIALIZING(5),
    MANIFESTED(6);

    private final int state;

    ManifestationState(int state) {
        this.state = state;
    }

    public int getState() {
        return state;
    }
}