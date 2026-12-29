package cprototype.com.rpgmetanoia.src.util;

import java.io.*;

public final class Serializer {

    private Serializer() {}

    public static byte[] serialize(
        Serializable object
    ) throws IOException {

        ByteArrayOutputStream bytes =
            new ByteArrayOutputStream();

        try (ObjectOutputStream output =
            new ObjectOutputStream(bytes)) {

            output.writeObject(object);
        }

        return bytes.toByteArray();
    }

    public static Object deserialize(
        byte[] data
    ) throws IOException, ClassNotFoundException {

        try (ObjectInputStream input =
            new ObjectInputStream(
                new ByteArrayInputStream(data)
            )) {

            return input.readObject();
        }
    }
}