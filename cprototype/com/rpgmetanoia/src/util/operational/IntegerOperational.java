package cprototype.com.rpgmetanoia.src.util.operational;

import cprototype.com.rpgmetanoia.src.blueprint.util.Operational;

public class IntegerOperational implements Operational<Integer>
{
    @Override
    public Integer addition(Integer[] obb)
    {
        int buildup = 0;
        for (int num : obb)
        {
            buildup += num;
        }
        return buildup;
    }
    @Override
    public Integer subtraction(Integer[] obb)
    {
        if (obb.length == 0) throw new IllegalArgumentException("At least one value is required.");
        int buildup = obb[0];
        for (int i = 1; i < obb.length; i++)
        {
            buildup -= obb[i];
        }
        return buildup;
    }
    @Override
    public Integer multiplication(Integer[] obb)
    {
        int buildup = 1;
        for (int num : obb)
        {
            buildup *= num;
        }
        return buildup;
    }
    @Override
    public Integer division(Integer[] obb)
    {
        if (obb.length == 0) throw new IllegalArgumentException("At least one value is required.");
        int buildup = obb[0];
        for (int i = 1; i < obb.length; i++)
        {
            buildup /= obb[i];
        }
        return buildup;
    }
}
