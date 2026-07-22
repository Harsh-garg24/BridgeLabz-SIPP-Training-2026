import java.util.Scanner;

/** Demonstrates multiple catch blocks with array access. */
public class MultipleCatchArrayOperations {
    private static void printValue(int[] numbers, int index) {
        try {
            System.out.println("Value at index " + index + ": " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Invalid index!");
        } catch (NullPointerException exception) {
            System.out.println("Array is not initialized!");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter array size (-1 for a null array): ");
            int size = scanner.nextInt();
            int[] numbers = size == -1 ? null : new int[size];

            if (numbers != null) {
                for (int i = 0; i < numbers.length; i++) {
                    System.out.print("Enter element " + i + ": ");
                    numbers[i] = scanner.nextInt();
                }
            }
            System.out.print("Enter index: ");
            printValue(numbers, scanner.nextInt());
        }
    }
}
