/** Thrown when an age does not meet the minimum access requirement. */
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
