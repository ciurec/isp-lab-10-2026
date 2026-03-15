package isp.lab5.exercise4;

public class TicketingService {
    private final PaymentProcessor paymentProcessor;

    public TicketingService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public boolean buyTicket(Customer customer, Event event, String ticketId) {
        Ticket ticket = event.findTicketById(ticketId);
        if (ticket == null) {
            return false;
        }

        if (!paymentProcessor.processPayment(customer, ticket.getPrice())) {
            return false;
        }

        return ticket.buyTicket();
    }

    public boolean validateAccess(Event event, String ticketId) {
        Ticket ticket = event.findTicketById(ticketId);
        if (ticket == null) {
            return false;
        }

        return ticket.validateTicket();
    }
}
