package isp.lab5.old.exercise4.old;

public class PaymentGateway {

    public boolean processPayment(double amount,double ticketPrice) {
        if (amount > 0) {
            return true;
        }
        return false;
    }
}

