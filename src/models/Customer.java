package models;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User {
    private final List<Booking> bookings = new ArrayList<>();

    public Customer(String userId, String name, String email) {
        super(userId, name, email);
    }

    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { bookings.add(booking); }
}
