import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Demonstrates handling a checked IOException. */
public class CheckedExceptionFileReader {
    public static void main(String[] args) {
        try {
            Files.lines(Path.of("data.txt")).forEach(System.out::println);
        } catch (IOException exception) {
            System.out.println("File not found");
        }
    }
}
