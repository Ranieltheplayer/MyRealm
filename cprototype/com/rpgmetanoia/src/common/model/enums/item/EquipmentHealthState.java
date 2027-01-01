package cprototype.com.rpgmetanoia.src.common.model.enums.item;

public enum EquipmentHealthState {
    DURABLE(100.00),
    SCRATCHED(75.00),
    DAMAGED(50.00),
    BROOKEN(25.00),
    FRAGMENTED(0.00);

    private final double state;

    EquipmentHealthState(double state) {
        this.state = state;
    }
    public double getState() {
        return state;
    }
}