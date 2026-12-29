package cprototype.com.rpgmetanoia.src.util.operational;

import cprototype.com.rpgmetanoia.src.blueprint.util.Operational;

public class StringOperational implements Operational<String>
{
    @Override
    public String addition(String[] obb)
    {
        StringBuilder buildup = new StringBuilder();
        for (String value : obb)
        {
            buildup.append(value);
        }
        return buildup.toString();
    }
    @Override
    public String subtraction(String[] obb)
    {
        throw new UnsupportedOperationException("String subtraction is not defined.");
    }
    @Override
    public String multiplication(String[] obb)
    {
        throw new UnsupportedOperationException("String multiplication is not defined.");
    }
    @Override
    public String division(String[] obb)
    {
        throw new UnsupportedOperationException("String division is not defined.");
    }
}
