package models;

import enums.SeatStatus;

public class ShowSeat {
    private final Seat seat;
    private double price;
    private SeatStatus status;

    public ShowSeat(Seat seat, double price) {
        this.seat = seat;
        this.price = price;
        this.status = SeatStatus.AVAILABLE;
    }

    public Seat getSeat() { return seat; }
    public double getPrice() { return price; }
    public SeatStatus getStatus() { return status; }

    public void setPrice(double price) { this.price = price; }
    public void setStatus(SeatStatus status) { this.status = status; }
}
