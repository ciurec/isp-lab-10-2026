package isp.lab5.exercise4;

import org.junit.Test;

import java.time.LocalDateTime;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class Exercise4Test {

    @Test
    public void shouldCreateEventAndAddTicketsFromOrganizerApp() {
        TicketingService service = new TicketingService(new SimplePaymentProcessor());
        OrganizerApp organizerApp = new OrganizerApp(service);

        Event concert = organizerApp.createConcertEvent("EV-01", "Rock", "Arena",
                LocalDateTime.of(2026, 7, 10, 20, 0));
        organizerApp.addTicket(concert, new Ticket("T-01", 100));
        organizerApp.addTicket(concert, new Ticket("T-02", 250));

        assertEquals("EV-01", concert.getEventId());
        assertEquals(2, concert.getTickets().size());
    }

    @Test
    public void shouldSellTicketThroughOrganizerApp() {
        TicketingService service = new TicketingService(new SimplePaymentProcessor());
        OrganizerApp organizerApp = new OrganizerApp(service);
        Event concert = organizerApp.createConcertEvent("EV-02", "Jazz", "Club",
                LocalDateTime.of(2026, 8, 5, 19, 30));
        Ticket ticket = new Ticket("T-10", 150);
        organizerApp.addTicket(concert, ticket);

        boolean sold = organizerApp.sellTicket(new Customer("C-01", "Ana", "ana@mail.com"), concert, "T-10");

        assertTrue(sold);
        assertEquals(TicketStatus.SOLD, ticket.getStatus());
    }

    @Test
    public void shouldRejectSellingUnknownTicket() {
        TicketingService service = new TicketingService(new SimplePaymentProcessor());
        OrganizerApp organizerApp = new OrganizerApp(service);
        Event concert = organizerApp.createConcertEvent("EV-03", "Indie", "Hall",
                LocalDateTime.of(2026, 9, 1, 18, 0));

        assertFalse(organizerApp.sellTicket(new Customer("C-02", "Mihai", "mihai@mail.com"), concert, "missing"));
    }

    @Test
    public void shouldValidateOnlySoldTicketAtCheckIn() {
        TicketingService service = new TicketingService(new SimplePaymentProcessor());
        OrganizerApp organizerApp = new OrganizerApp(service);
        CheckInApp checkInApp = new CheckInApp(service);
        Event concert = organizerApp.createConcertEvent("EV-04", "Festival", "Square",
                LocalDateTime.of(2026, 10, 20, 17, 0));
        Ticket ticket = new Ticket("T-20", 200);
        organizerApp.addTicket(concert, ticket);

        assertFalse(checkInApp.checkIn(concert, "T-20"));
        assertTrue(organizerApp.sellTicket(new Customer("C-03", "Ioana", "ioana@mail.com"), concert, "T-20"));
        assertTrue(checkInApp.checkIn(concert, "T-20"));
        assertFalse(checkInApp.checkIn(concert, "T-20"));
        assertEquals(TicketStatus.VALIDATED, ticket.getStatus());
    }
}
