package models;

public class Ticket {
    private final String ticketId;
    private final Booking booking;

    public Ticket(String ticketId, Booking booking) {
        this.ticketId = ticketId;
        this.booking = booking;
    }

    public String getTicketId() { return ticketId; }
    public Booking getBooking() { return booking; }

    public void printTicket() {
        Booking b = booking;
        System.out.println("===== TICKET =====");
        System.out.println("Ticket  : " + ticketId);
        System.out.println("Movie   : " + b.getShow().getMovie().getTitle());
        System.out.println("Screen  : " + b.getShow().getScreen().getName());
        System.out.println("Time    : " + b.getShow().getStartTime());
        System.out.print("Seats   : ");
        b.getSeats().forEach(s -> System.out.print(s.getSeat().getSeatId() + " "));
        System.out.println();
        System.out.printf("Amount  : Rs %.2f%n", b.getAmount());
        System.out.println("Status  : " + b.getStatus());
        System.out.println("==================");
    }
}
