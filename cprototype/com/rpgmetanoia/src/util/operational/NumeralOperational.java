package cprototype.com.rpgmetanoia.src.util.operational;

import cprototype.com.rpgmetanoia.src.blueprint.util.Operational;

public class NumeralOperational implements Operational<Long>
{
    @Override
    public Long addition(Long[] obb)
    {
        long buildup = 0L;
        for (long num : obb)
        {
            buildup += num;
        }
        return buildup;
    }
    @Override
    public Long subtraction(Long[] obb)
    {
        if (obb.length == 0) throw new IllegalArgumentException("At least one value is required.");
        long buildup = obb[0];
        for (int i = 1; i < obb.length; i++)
        {
            buildup -= obb[i];
        }
        return buildup;
    }
    @Override
    public Long multiplication(Long[] obb)
    {
        long buildup = 1L;
        for (long num : obb)
        {
            buildup *= num;
        }
        return buildup;
    }
    @Override
    public Long division(Long[] obb)
    {
        if (obb.length == 0) throw new IllegalArgumentException("At least one value is required.");
        long buildup = obb[0];
        for (int i = 1; i < obb.length; i++)
        {
            buildup /= obb[i];
        }
        return buildup;
    }
}
