package isp.lab5.exercise4;

import java.time.LocalDateTime;

public class OrganizerApp {
    private final TicketingService ticketingService;

    public OrganizerApp(TicketingService ticketingService) {
        this.ticketingService = ticketingService;
    }

    public Event createConcertEvent(String eventId, String name, String venue, LocalDateTime eventDate) {
        return new ConcertEvent(eventId, name, venue, eventDate);
    }

    public void addTicket(Event event, Ticket ticket) {
        event.addTicket(ticket);
        System.out.println("Organizer added ticket " + ticket.getTicketId() + " to event " + event.getName());
    }

    public boolean sellTicket(Customer customer, Event event, String ticketId) {
        boolean sold = ticketingService.buyTicket(customer, event, ticketId);
        System.out.println("Organizer app sale for ticket " + ticketId + ": " + sold);
        return sold;
    }
}

