package cprototype.com.rpgmetanoia.src.util;

import java.util.UUID;

public class UniqueIDGenerator {
    
    private UniqueIDGenerator() {}
    
    public static UUID generateUUID()
    {
        return UUID.randomUUID();
    }
}