abstract class Payment {
    public abstract void pay(double amount);
}

class UPI extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via UPI");
    }
}

class CreditCard extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Credit Card");
    }
}

public class PaymentAbstract {
    public static void main(String[] args) {
        Payment p1 = new UPI();
        Payment p2 = new CreditCard();
        p1.pay(100);
        p2.pay(200);
    }
}