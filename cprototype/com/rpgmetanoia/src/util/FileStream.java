package cprototype.com.rpgmetanoia.src.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FileStream {

    private FileStream() {}

    public static void write(
        Path path,
        byte[] data
    ) throws IOException {

        Files.write(path, data);
    }

    public static byte[] read(
        Path path
    ) throws IOException {

        return Files.readAllBytes(path);
    }
}