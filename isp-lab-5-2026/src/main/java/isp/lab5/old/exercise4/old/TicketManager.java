package isp.lab5.old.exercise4.old;

import java.util.ArrayList;
import java.util.List;

public class TicketManager {

    private List<Ticket> availableTickets = new ArrayList<>();
    private final PaymentGateway paymentGateway;

    public TicketManager(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void setAvailableTickets(List<Ticket> availableTickets) {
        this.availableTickets = availableTickets;
    }

    public boolean buyTicket(String ticketId, double amount) {
//
//        for (Ticket ticket : availableTickets) {
//            if (ticket.getTicketId().equals(ticketId) && ticket.getStatus() == TicketStatus.AVAILABLE) {
//                if (paymentGateway.processPayment(amount, ticket.getPrice())) {
//                    ticket.setStatus(TicketStatus.SOLD);
//                    System.out.println("Ticket " + ticketId + " bought successfully");
//                    return true;
//                }
//            }
//        }
//        System.out.println("Ticket " + ticketId + " is not available or payment failed");
//        return false;
        return false;
    }

    public void genererateTicket(String ticketId, double price) {
        Ticket ticket = new Ticket(ticketId, price);
        availableTickets.add(ticket);
    }
}
