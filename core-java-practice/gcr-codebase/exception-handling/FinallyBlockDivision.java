import java.util.Scanner;

/** Demonstrates that finally executes whether or not an exception occurs. */
public class FinallyBlockDivision {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter first number: ");
            int firstNumber = scanner.nextInt();
            System.out.print("Enter second number: ");
            int secondNumber = scanner.nextInt();

            try {
                System.out.println("Result: " + (firstNumber / secondNumber));
            } catch (ArithmeticException exception) {
                System.out.println("Cannot divide by zero");
            } finally {
                System.out.println("Operation completed");
            }
        }
    }
}
