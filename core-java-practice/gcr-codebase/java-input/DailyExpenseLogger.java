import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/** Appends one daily expense to expenses.txt. */
public class DailyExpenseLogger {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             FileWriter writer = new FileWriter("expenses.txt", true)) {
            System.out.print("Enter expense category: ");
            String category = scanner.nextLine();
            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();

            writer.write(category + " - " + amount + System.lineSeparator());
            System.out.println("Expense saved successfully.");
        } catch (IOException exception) {
            System.out.println("Unable to save expense.");
        }
    }
}
