package isp.lab5.exercise4.old;

import isp.lab5.exercise4.TicketManager;

public class UserApp {

    private TicketManager ticketingService;

    public UserApp(TicketManager ticketingService) {
        this.ticketingService = ticketingService;
    }

    public void buyTicket(Ticket ticket) {
        System.out.println("Organizer added ticket " + ticket.getTicketId());
    }

    public Ticket viewTicket(String ticketId) {
        return new Ticket("1", 10);
    }
}

