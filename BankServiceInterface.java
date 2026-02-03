interface BankService {
    void deposit(double amount);
    void withdraw(double amount);
}

class SavingsAccount implements BankService {
    double balance = 0;
    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + ", Balance: " + balance);
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew " + amount + ", Balance: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

class CurrentAccount implements BankService {
    double balance = 0;
    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + ", Balance: " + balance);
    }
    @Override
    public void withdraw(double amount) {
        balance -= amount; // Assume overdraft
        System.out.println("Withdrew " + amount + ", Balance: " + balance);
    }
}

public class BankServiceInterface {
    public static void main(String[] args) {
        BankService sa = new SavingsAccount();
        BankService ca = new CurrentAccount();
        sa.deposit(1000);
        sa.withdraw(500);
        ca.deposit(1000);
        ca.withdraw(1500);
    }
}