package isp.lab5.exercise4;

import java.time.LocalDateTime;

public class UserApp {

    private TicketService ticketingService;

    public UserApp(TicketService ticketingService) {
        this.ticketingService = ticketingService;
    }

    public void buyTicket(Ticket ticket) {
        System.out.println("Organizer added ticket " + ticket.getTicketId());
    }

    public Ticket viewTicket(String ticketId) {
        return new Ticket("1", 10);
    }
}

