package isp.lab5.exercise4;

public class Ticket {
    private final String ticketId;
    private final double price;
    private TicketStatus status;

    public Ticket(String ticketId, double price) {
        this.ticketId = ticketId;
        this.price = price;
        this.status = TicketStatus.AVAILABLE;
    }

    public String getTicketId() {
        return ticketId;
    }

    public double getPrice() {
        return price;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public boolean buyTicket() {
        if (status != TicketStatus.AVAILABLE) {
            return false;
        }
        status = TicketStatus.SOLD;
        return true;
    }

    public boolean validateTicket() {
        if (status != TicketStatus.SOLD) {
            return false;
        }
        status = TicketStatus.VALIDATED;
        return true;
    }

    @Override
    public String toString() {
        return "Ticket{ticketId='" + ticketId + "', price=" + price + ", status=" + status + "}";
    }
}
