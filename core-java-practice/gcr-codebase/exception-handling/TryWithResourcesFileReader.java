import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Demonstrates automatic resource closing with try-with-resources. */
public class TryWithResourcesFileReader {
    public static void main(String[] args) {
        try (BufferedReader reader = Files.newBufferedReader(Path.of("info.txt"))) {
            System.out.println(reader.readLine());
        } catch (IOException exception) {
            System.out.println("Error reading file");
        }
    }
}
