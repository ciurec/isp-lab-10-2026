package isp.lab5.old.exercise4.old;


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

