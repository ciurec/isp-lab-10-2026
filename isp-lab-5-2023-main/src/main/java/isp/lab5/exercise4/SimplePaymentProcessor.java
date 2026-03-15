package isp.lab5.exercise4;

public class SimplePaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(Customer customer, double amount) {
        System.out.println("Processing payment of " + amount + " for " + customer.getName());
        return customer != null && amount > 0;
    }
}

