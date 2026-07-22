/** Level 2: simulates deposit, withdrawal, and balance viewing in an ATM. */
public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Priya", "ACC1001", 5000);
        account.deposit(1500);
        account.withdraw(2000);
        account.displayBalance();
    }
}

class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private double balance;
    public BankAccount(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder; this.accountNumber = accountNumber; this.balance = balance;
    }
    public String getAccountHolder() { return accountHolder; }
    public void setAccountHolder(String accountHolder) { this.accountHolder = accountHolder; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) { balance -= amount; return true; }
        System.out.println("Insufficient balance or invalid amount.");
        return false;
    }
    public void displayBalance() { System.out.println("Current balance: " + balance); }
}
