package org.example;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class FileReader {
    final static String filePath = "src/main/resources/russian_nouns.txt"; // Replace with the actual file path
    public static List<String> read() throws IOException {
        return Files.readAllLines(Paths.get(filePath)).stream().filter(x -> x.length() == 5).toList();
    }
}
