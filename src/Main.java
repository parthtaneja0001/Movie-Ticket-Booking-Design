import enums.*;
import models.*;
import services.*;
import strategies.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // ── Services ──────────────────────────────────────────────
        AdminService adminService = new AdminService();
        SearchService searchService = new SearchService();
        SeatLockService seatLockService = new SeatLockService(Duration.ofMinutes(10));
        IPricingStrategy pricing = new WeekendPricing(1.3);
        BookingService bookingService = new BookingService(seatLockService, pricing);
        TicketService ticketService = new TicketService();

        // ── Admin: seed data ──────────────────────────────────────
        City mumbai = new City("Mumbai");

        Theater pvr = new Theater("T1", "PVR Phoenix", mumbai);
        adminService.addTheater(pvr);

        Screen screen1 = new Screen("S1", "Screen 1", pvr);
        screen1.addSeat(new Seat("A1", SeatType.PLATINUM, 500));
        screen1.addSeat(new Seat("A2", SeatType.PLATINUM, 500));
        screen1.addSeat(new Seat("B1", SeatType.GOLD, 350));
        screen1.addSeat(new Seat("B2", SeatType.GOLD, 350));
        screen1.addSeat(new Seat("C1", SeatType.SILVER, 200));
        screen1.addSeat(new Seat("C2", SeatType.SILVER, 200));
        adminService.addScreen(pvr, screen1);

        Movie inception = new Movie("M1", "Inception", 148,
                Arrays.asList("English", "Hindi"), "Sci-Fi");
        adminService.addMovie(inception);

        Show saturdayShow = new Show("SH1", inception, screen1,
                LocalDateTime.of(2026, 4, 4, 19, 0)); // Saturday
        adminService.addShow(saturdayShow);

        // ── Customer flow ─────────────────────────────────────────
        Customer customer = new Customer("U1", "Parth", "parth@email.com");

        System.out.println("\n=== Movies in Mumbai ===");
        searchService.getMovies(mumbai).forEach(m ->
                System.out.println("  " + m.getTitle() + " " + m.getLanguages()));

        System.out.println("\n=== Shows for Inception ===");
        searchService.getShows(mumbai, inception).forEach(s ->
                System.out.println("  " + s.getShowId() + " | "
                        + s.getScreen().getTheater().getName() + " | " + s.getStartTime()));

        System.out.println("\n=== Seat Map ===");
        saturdayShow.getShowSeats().forEach(ss ->
                System.out.printf("  %s | %-8s | %-9s | Rs %.0f%n",
                        ss.getSeat().getSeatId(), ss.getSeat().getType(),
                        ss.getStatus(), ss.getPrice()));

        // Select 2 Gold seats
        List<ShowSeat> selected = List.of(
                saturdayShow.getShowSeats().get(2),
                saturdayShow.getShowSeats().get(3));

        System.out.println("\n=== Create Booking (lock + price) ===");
        Booking booking = bookingService.createBooking(customer, saturdayShow, selected);
        System.out.printf("  Booking %s | Rs %.2f | %s%n",
                booking.getBookingId(), booking.getAmount(), booking.getStatus());

        System.out.println("\n=== Seat Map after lock ===");
        saturdayShow.getShowSeats().forEach(ss ->
                System.out.printf("  %s | %-9s%n", ss.getSeat().getSeatId(), ss.getStatus()));

        System.out.println("\n=== Confirm Booking (pay via UPI) ===");
        PaymentService upiPayment = new PaymentService(new UpiPayment());
        bookingService.confirmBooking(booking, upiPayment);
        System.out.println("  Status: " + booking.getStatus());

        System.out.println("\n=== Generate Ticket ===");
        Ticket ticket = ticketService.generateTicket(booking);
        ticket.printTicket();

        System.out.println("\n=== Seat Map after booking ===");
        saturdayShow.getShowSeats().forEach(ss ->
                System.out.printf("  %s | %-9s%n", ss.getSeat().getSeatId(), ss.getStatus()));

        System.out.println("\n=== Cancel Booking ===");
        bookingService.cancelBooking(booking, upiPayment);
        System.out.println("  Status: " + booking.getStatus());

        System.out.println("\n=== Seat Map after cancel ===");
        saturdayShow.getShowSeats().forEach(ss ->
                System.out.printf("  %s | %-9s%n", ss.getSeat().getSeatId(), ss.getStatus()));
    }
}
