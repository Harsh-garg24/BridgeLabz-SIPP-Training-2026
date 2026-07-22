/** Thrown when an account does not contain enough money for a withdrawal. */
public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
