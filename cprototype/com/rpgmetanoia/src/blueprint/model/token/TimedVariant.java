package cprototype.com.rpgmetanoia.src.blueprint.model.token;

public abstract class TimedVariant {
    private int time;
    
    public TimedVariant(
    int time)
    {
        this.time = time;
    }
    
    public abstract void resetTime();
    public abstract void handleTime();
}