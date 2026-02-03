abstract class Payment {
    public abstract void processPayment();
}

class UPI extends Payment {
    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment");
    }
}

class CreditCard extends Payment {
    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card payment");
    }
}

public class PaymentProcessing {
    public static void main(String[] args) {
        Payment[] payments = { new UPI(), new CreditCard() };
        for (Payment p : payments) {
            p.processPayment();
        }
    }
}