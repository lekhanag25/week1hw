// ATM Simulation: Create an ATM class with balance. Methods: deposit, withdraw, checkBalance. Simulate basic operations.
public class ATM {
    double balance;

    // Constructor
    public ATM(double initialBalance) {
        this.balance = initialBalance;
    }

    // Method to deposit amount
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + ". New balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method to withdraw amount
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount + ". New balance: $" + balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance. Current balance: $" + balance);
        }
    }

    // Method to check balance
    public void checkBalance() {
        System.out.println("Current balance: $" + balance);
    }

    // Main method for demonstration
    public static void main(String[] args) {
        ATM atm = new ATM(1000.0);
        atm.checkBalance();
        atm.deposit(500.0);
        atm.withdraw(200.0);
        atm.withdraw(1500.0); // Should fail
        atm.checkBalance();
    }
}