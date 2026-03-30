package models;

import enums.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;

public class Booking {
    private final String bookingId;
    private final User user;
    private final Show show;
    private final List<ShowSeat> seats;
    private final double amount;
    private BookingStatus status;
    private Payment payment;
    private final LocalDateTime createdAt;

    public Booking(String bookingId, User user, Show show,
                   List<ShowSeat> seats, double amount) {
        this.bookingId = bookingId;
        this.user = user;
        this.show = show;
        this.seats = seats;
        this.amount = amount;
        this.status = BookingStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public String getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public Show getShow() { return show; }
    public List<ShowSeat> getSeats() { return seats; }
    public double getAmount() { return amount; }
    public BookingStatus getStatus() { return status; }
    public Payment getPayment() { return payment; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setStatus(BookingStatus status) { this.status = status; }
    public void setPayment(Payment payment) { this.payment = payment; }
}
