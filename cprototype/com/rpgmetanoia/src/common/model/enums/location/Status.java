package cprototype.com.rpgmetanoia.src.common.model.enums.location;

public enum Status {
    IDLE(1),
    WORKING(2),

    ACTIVE(3),
    INACTIVE(4),

    CHANGING(5),
    CHANGED(6),
    
    DESTROYED(7),
    RESETTING(8);

    private final int status;

    Status(int status) {
        this.status = status;
    }
    public int getStatus() {
        return status;
    }
}