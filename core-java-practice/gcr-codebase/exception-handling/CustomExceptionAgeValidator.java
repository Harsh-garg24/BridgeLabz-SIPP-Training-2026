import java.util.Scanner;

/** Demonstrates a user-defined checked exception. */
public class CustomExceptionAgeValidator {
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your age: ");
            validateAge(scanner.nextInt());
            System.out.println("Access granted!");
        } catch (InvalidAgeException exception) {
            System.out.println("Age must be 18 or above");
        }
    }
}
