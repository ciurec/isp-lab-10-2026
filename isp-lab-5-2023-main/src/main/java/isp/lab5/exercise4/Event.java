package isp.lab5.exercise4;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Event {
    private final String eventId;
    private final String name;
    private final String venue;
    private final LocalDateTime eventDate;
    private final List<Ticket> tickets;

    protected Event(String eventId, String name, String venue, LocalDateTime eventDate) {
        this.eventId = eventId;
        this.name = name;
        this.venue = venue;
        this.eventDate = eventDate;
        this.tickets = new ArrayList<>();
    }

    public String getEventId() {
        return eventId;
    }

    public String getName() {
        return name;
    }

    public String getVenue() {
        return venue;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public List<Ticket> getTickets() {
        return Collections.unmodifiableList(tickets);
    }

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public Ticket findTicketById(String ticketId) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId().equals(ticketId)) {
                return ticket;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Event{eventId='" + eventId + "', name='" + name + "', venue='" + venue
                + "', eventDate=" + eventDate + ", tickets=" + tickets + "}";
    }
}
