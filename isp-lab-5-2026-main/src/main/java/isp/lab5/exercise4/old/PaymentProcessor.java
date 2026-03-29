package isp.lab5.exercise4.old;

public class PaymentProcessor {

    public boolean processPayment(double amount, double ticketPrice) {
        System.out.println("Processing payment of " + amount);
        if (amount >= ticketPrice) {
            System.out.println("Payment successful");
            return true;
        }
        System.out.println("Payment failed: insufficient funds");
        return false;
    }
}

