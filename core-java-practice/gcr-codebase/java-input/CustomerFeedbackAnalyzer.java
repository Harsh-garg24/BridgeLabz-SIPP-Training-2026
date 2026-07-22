import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/** Counts 'good' feedback messages from the first five lines of feedback.txt. */
public class CustomerFeedbackAnalyzer {
    public static void main(String[] args) {
        int goodFeedbackCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader("feedback.txt"))) {
            for (int i = 0; i < 5; i++) {
                String feedback = reader.readLine();
                if (feedback == null) {
                    break;
                }
                if (feedback.toLowerCase().contains("good")) {
                    goodFeedbackCount++;
                }
            }
            System.out.println("Good Feedback Count = " + goodFeedbackCount);
        } catch (FileNotFoundException exception) {
            System.out.println("Feedback file was not found.");
        } catch (IOException exception) {
            System.out.println("Unable to read feedback.");
        }
    }
}
