package isp.lab5.old.exercise4.old;


public class Ticket {

    final String ticketId;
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

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Ticket{ticketId='" + ticketId + "', price=" + price + ", status=" + status + "}";
    }
}
