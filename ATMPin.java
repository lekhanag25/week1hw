// ATM PIN Validation: Private balance, pin. Methods: validatePin, withdraw(if pin correct).
public class ATMPin {
    private double balance;
    private int pin;

    // Constructor
    public ATMPin(double initialBalance, int pin) {
        this.balance = initialBalance;
        this.pin = pin;
    }

    // Method to validate PIN
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Method to withdraw with PIN validation
    public void withdraw(double amount, int enteredPin) {
        if (validatePin(enteredPin)) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn $" + amount + ". New balance: $" + balance);
            } else {
                System.out.println("Invalid amount or insufficient balance.");
            }
        } else {
            System.out.println("Invalid PIN.");
        }
    }

    // Method to get balance (for demo)
    public double getBalance() {
        return balance;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        ATMPin atm = new ATMPin(1000.0, 1234);
        System.out.println("Initial balance: $" + atm.getBalance());
        atm.withdraw(200.0, 1234); // Correct PIN
        atm.withdraw(500.0, 1111); // Wrong PIN
        System.out.println("Final balance: $" + atm.getBalance());
    }
}