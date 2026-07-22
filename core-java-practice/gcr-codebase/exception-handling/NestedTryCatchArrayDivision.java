import java.util.Scanner;

/** Demonstrates nested try-catch blocks. */
public class NestedTryCatchArrayDivision {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40};

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter array index: ");
            int index = scanner.nextInt();
            System.out.print("Enter divisor: ");
            int divisor = scanner.nextInt();

            try {
                int value = numbers[index];
                try {
                    System.out.println("Division result: " + (value / divisor));
                } catch (ArithmeticException exception) {
                    System.out.println("Cannot divide by zero!");
                }
            } catch (ArrayIndexOutOfBoundsException exception) {
                System.out.println("Invalid array index!");
            }
        }
    }
}
