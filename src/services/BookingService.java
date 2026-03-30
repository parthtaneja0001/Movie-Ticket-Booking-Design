package services;

import enums.BookingStatus;
import enums.SeatStatus;
import models.*;
import strategies.IPricingStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// SRP: orchestrates booking flow
// DIP: depends on abstractions (SeatLockService, PaymentService, IPricingStrategy)
public class BookingService {
    private final SeatLockService seatLockService;
    private final IPricingStrategy pricingStrategy;
    private final List<Booking> allBookings = new ArrayList<>();

    public BookingService(SeatLockService seatLockService, IPricingStrategy pricingStrategy) {
        this.seatLockService = seatLockService;
        this.pricingStrategy = pricingStrategy;
    }

    public Booking createBooking(User user, Show show, List<ShowSeat> seats) {
        // lock seats
        boolean locked = seatLockService.lockSeats(seats, user);
        if (!locked) {
            throw new RuntimeException("Could not lock selected seats — already taken");
        }

        // calculate total with pricing strategy
        double total = 0;
        for (ShowSeat ss : seats) {
            double price = pricingStrategy.calculatePrice(ss.getSeat(), show);
            price = Math.max(price, ss.getSeat().getBasePrice()); // never below base
            ss.setPrice(price);
            total += price;
        }

        Booking booking = new Booking(UUID.randomUUID().toString(),
                user, show, seats, total);
        allBookings.add(booking);

        if (user instanceof Customer) {
            ((Customer) user).addBooking(booking);
        }
        return booking;
    }

    public boolean confirmBooking(Booking booking, PaymentService paymentService) {
        boolean paid = paymentService.processPayment(booking);
        if (paid) {
            booking.setStatus(BookingStatus.CONFIRMED);
            for (ShowSeat ss : booking.getSeats()) {
                ss.setStatus(SeatStatus.BOOKED);
            }
            return true;
        }
        // payment failed — release locks
        seatLockService.unlockSeats(booking.getSeats());
        booking.setStatus(BookingStatus.CANCELLED);
        return false;
    }

    public boolean cancelBooking(Booking booking, PaymentService paymentService) {
        booking.setStatus(BookingStatus.CANCELLED);
        // free seats
        for (ShowSeat ss : booking.getSeats()) {
            ss.setStatus(SeatStatus.AVAILABLE);
        }
        // refund
        if (booking.getPayment() != null) {
            paymentService.refundPayment(booking.getPayment());
        }
        return true;
    }

    public List<Booking> getBookingHistory(User user) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : allBookings) {
            if (b.getUser().getUserId().equals(user.getUserId())) {
                result.add(b);
            }
        }
        return result;
    }
}
