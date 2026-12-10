package cprototype.com.rpgmetanoia.src.util;

public class Gate 
{
    public static <T> boolean[] push(T[] slots, T value) 
    {
        boolean[] result = {false, false};
        if (value == null) return result;
        
        for (int i = 0; i < slots.length; i++) 
        {
            if (slots[i] == null) {
                slots[i] = value;
                return new boolean[] {true, true};
            }
        }
        result[0] = true;
        return result;
    }

    public static <T> T popAndReturn(T[] slots) 
    {
        for (int i = slots.length - 1; i >= 0; i--)
        {
            if (slots[i] != null)
            {
                T value = slots[i];
                slots[i] = null;
                return value;
            }
        }
        return null;
    }
    
    public static <T> T get(T[] slots, int slot) 
    {
        if (slot < 0 || slot >= slots.length) return null;
        return slots[slot];
    }
    
    public static <T> void pop(T[] slots) 
    {
        for (int i = slots.length - 1; i >= 0; i--) 
        {
            if (slots[i] != null)
            {
                slots[i] = null;
                return;
            }
        }
    }
}