package cprototype.com.rpgmetanoia.src.util.operational;

import cprototype.com.rpgmetanoia.src.common.util.Context;
import cprototype.com.rpgmetanoia.src.blueprint.util.Operational;

public class ContextOperational implements Operational<Context<?>>
{
    @Override
    public Context<?> addition(Context<?>[] obb)
    {
        throw new UnsupportedOperationException("Context addition is not defined.");
    }
    @Override
    public Context<?> subtraction(Context<?>[] obb)
    {
        throw new UnsupportedOperationException("Context subtraction is not defined.");
    }
    @Override
    public Context<?> multiplication(Context<?>[] obb)
    {
        throw new UnsupportedOperationException("Context multiplication is not defined.");
    }
    @Override
    public Context<?> division(Context<?>[] obb)
    {
        throw new UnsupportedOperationException("Context division is not defined.");
    }
}
