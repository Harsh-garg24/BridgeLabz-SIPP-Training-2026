import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/** Reads name/marks records and appends report cards to a new file. */
public class SchoolResultPortal {
    private static final String INPUT_FILE = "student_results.txt";
    private static final String OUTPUT_FILE = "report_cards.txt";

    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader(INPUT_FILE));
             BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE, true))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // Example: Asha,85,90,88
                if (parts.length < 2) {
                    continue;
                }

                double total = 0;
                for (int i = 1; i < parts.length; i++) {
                    total += Double.parseDouble(parts[i].trim());
                }
                double average = total / (parts.length - 1);
                String report = String.format("Student: %s | Average: %.2f", parts[0].trim(), average);
                writer.write(report);
                writer.newLine();
                System.out.println(report);
            }
        } catch (FileNotFoundException exception) {
            System.out.println("Student result file was not found.");
        } catch (IOException | NumberFormatException exception) {
            System.out.println("Unable to process student results: " + exception.getMessage());
        }
    }
}
