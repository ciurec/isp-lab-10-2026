package isp.lab5.exercise4;

public class CheckInApp {
    private final TicketingService ticketingService;

    public CheckInApp(TicketingService ticketingService) {
        this.ticketingService = ticketingService;
    }

    public boolean checkIn(Event event, String ticketId) {
        boolean validated = ticketingService.validateAccess(event, ticketId);
        System.out.println("Check-in for ticket " + ticketId + ": " + validated);
        return validated;
    }
}

