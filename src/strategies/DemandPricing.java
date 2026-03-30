package strategies;

import enums.SeatStatus;
import models.Seat;
import models.Show;

public class DemandPricing implements IPricingStrategy {
    private final double threshold;
    private final double multiplier;

    public DemandPricing(double threshold, double multiplier) {
        this.threshold = threshold;
        this.multiplier = multiplier;
    }

    @Override
    public double calculatePrice(Seat seat, Show show) {
        long total = show.getShowSeats().size();
        long booked = show.getShowSeats().stream()
                .filter(ss -> ss.getStatus() != SeatStatus.AVAILABLE).count();
        double occupancy = total > 0 ? (double) booked / total : 0;

        if (occupancy >= threshold) {
            return seat.getBasePrice() * multiplier;
        }
        return seat.getBasePrice();
    }
}
