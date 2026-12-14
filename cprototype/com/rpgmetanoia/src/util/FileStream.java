package cprototype.com.rpgmetanoia.src.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileStream {

    private FileStream() {}

    public static String read(Path path)
            throws IOException {

        return Files.readString(path);
    }

    public static void write(Path path, String content)
            throws IOException {

        Files.writeString(path, content);
    }
}