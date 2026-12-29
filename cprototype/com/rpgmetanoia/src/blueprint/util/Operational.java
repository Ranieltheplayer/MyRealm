package cprototype.com.rpgmetanoia.src.blueprint.util;

public interface Operational<T>
{
    public T addition(T[] obb);
    public T subtraction(T[] obb);
    public T multiplication(T[] obb);
    public T division(T[] obb);
}