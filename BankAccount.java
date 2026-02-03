// Bank Account: Create a BankAccount class with accountHolderName, balance. Methods: deposit(amount), withdraw(amount). Create object and perform operations.
public class BankAccount {
    String accountHolderName;
    double balance;

    // Constructor
    public BankAccount(String accountHolderName, double balance) {
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Method to deposit amount
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + ". New balance: $" + balance);
    }

    // Method to withdraw amount
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount + ". New balance: $" + balance);
        } else {
            System.out.println("Insufficient balance. Current balance: $" + balance);
        }
    }

    // Main method for demonstration
    public static void main(String[] args) {
        BankAccount account = new BankAccount("John Doe", 1000.0);
        account.deposit(500.0);
        account.withdraw(200.0);
        account.withdraw(1500.0); // Should show insufficient balance
    }
}