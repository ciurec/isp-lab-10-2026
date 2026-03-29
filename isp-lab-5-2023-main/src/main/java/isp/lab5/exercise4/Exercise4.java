package isp.lab5.exercise4;


public class Exercise4 {

    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        TicketManager ticketManager = new TicketManager(paymentProcessor);
        ticketManager.genererateTicket("1", 10);
        ticketManager.buyTicket("1", 10);
    }
}
