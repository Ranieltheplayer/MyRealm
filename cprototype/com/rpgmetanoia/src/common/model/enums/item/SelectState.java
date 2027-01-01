package cprototype.com.rpgmetanoia.src.common.model.enums.item;

public enum SelectState {
    SELECTED(1),
    UNSELECTED(2);

    private final int state;

    SelectState(int state)
    {
        this.state = state;
    }
    public int getState()
    {
        return state;
    }
}