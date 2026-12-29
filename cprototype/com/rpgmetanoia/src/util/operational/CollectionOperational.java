package cprototype.com.rpgmetanoia.src.util.operational;

import java.util.ArrayList;
import java.util.Collection;

import cprototype.com.rpgmetanoia.src.blueprint.util.Operational;

public class CollectionOperational implements Operational<Collection<?>>
{
    @Override
    public Collection<?> addition(Collection<?>[] obb)
    {
        Collection<Object> buildup = new ArrayList<>();
        for (Collection<?> values : obb)
        {
            buildup.addAll(values);
        }
        return buildup;
    }
    @Override
    public Collection<?> subtraction(Collection<?>[] obb)
    {
        if (obb.length == 0) throw new IllegalArgumentException("At least one collection is required.");
        Collection<Object> buildup = new ArrayList<>(obb[0]);
        for (int i = 1; i < obb.length; i++)
        {
            buildup.removeAll(obb[i]);
        }
        return buildup;
    }
    @Override
    public Collection<?> multiplication(Collection<?>[] obb)
    {
        if (obb.length == 0) throw new IllegalArgumentException("At least one collection is required.");
        Collection<Object> buildup = new ArrayList<>(obb[0]);
        for (int i = 1; i < obb.length; i++)
        {
            buildup.retainAll(obb[i]);
        }
        return buildup;
    }
    @Override
    public Collection<?> division(Collection<?>[] obb)
    {
        throw new UnsupportedOperationException("Collection division is not defined.");
    }
}
