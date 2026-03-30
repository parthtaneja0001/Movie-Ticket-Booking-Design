package services;

import models.Booking;
import models.Ticket;

import java.util.UUID;

// SRP: only generates tickets from confirmed bookings
public class TicketService {

    public Ticket generateTicket(Booking booking) {
        return new Ticket(UUID.randomUUID().toString(), booking);
    }
}
