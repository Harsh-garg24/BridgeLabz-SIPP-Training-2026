import java.util.Scanner;

/** Demonstrates checked and custom exceptions in a bank transaction. */
public class BankTransactionSystem {
    private double balance;

    public BankTransactionSystem(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid amount!");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        balance -= amount;
    }

    public static void main(String[] args) {
        BankTransactionSystem account = new BankTransactionSystem(1_000);

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter withdrawal amount: ");
            double amount = scanner.nextDouble();
            account.withdraw(amount);
            System.out.println("Withdrawal successful, new balance: " + account.balance);
        } catch (InsufficientBalanceException exception) {
            System.out.println("Insufficient balance!");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid amount!");
        }
    }
}
