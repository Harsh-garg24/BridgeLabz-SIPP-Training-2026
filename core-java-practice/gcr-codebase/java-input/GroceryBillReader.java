import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/** Reads bill.txt, prints every line, and reports its line count. */
public class GroceryBillReader {
    public static void main(String[] args) {
        int lineCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("bill.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lineCount++;
            }
            System.out.println("Total lines: " + lineCount);
        } catch (FileNotFoundException exception) {
            System.out.println("Bill file was not found.");
        } catch (IOException exception) {
            System.out.println("Unable to read bill.");
        }
    }
}
