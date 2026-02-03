// Bank Account with Validation: Private balance. Methods: deposit(amount>0), withdraw(if sufficient), getBalance().
public class BankAccountEncap {
    private double balance;

    // Constructor
    public BankAccountEncap(double initialBalance) {
        this.balance = initialBalance;
    }

    // Method to deposit amount with validation
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + ". New balance: $" + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Method to withdraw amount with validation
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount + ". New balance: $" + balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance. Current balance: $" + balance);
        }
    }

    // Method to get balance
    public double getBalance() {
        return balance;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        BankAccountEncap account = new BankAccountEncap(1000.0);
        System.out.println("Initial balance: $" + account.getBalance());
        account.deposit(500.0);
        account.withdraw(200.0);
        account.withdraw(1500.0); // Should fail
        System.out.println("Final balance: $" + account.getBalance());
    }
}