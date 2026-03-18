package isp.lab5.exercise4;

import java.util.ArrayList;
import java.util.List;

public class TicketService {

    private List<Ticket> availableTickets = new ArrayList<>();
    private final PaymentProcessor paymentProcessor;

    public TicketService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void setAvailableTickets(List<Ticket> availableTickets) {
        this.availableTickets = availableTickets;
    }

    public boolean buyTicket(String ticketId, double amount) {

        for (Ticket ticket : availableTickets) {
            if (ticket.getTicketId().equals(ticketId) && ticket.getStatus() == TicketStatus.AVAILABLE) {
                if (paymentProcessor.processPayment(amount, ticket.getPrice())) {
                    ticket.setStatus(TicketStatus.SOLD);
                    System.out.println("Ticket " + ticketId + " bought successfully");
                    return true;
                }
            }
        }
        System.out.println("Ticket " + ticketId + " is not available or payment failed");
        return false;
    }

    public void genererateTicket(String ticketId, double price) {
        Ticket ticket = new Ticket(ticketId, price);
        availableTickets.add(ticket);
    }
}
