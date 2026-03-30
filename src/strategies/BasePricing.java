package strategies;

import models.Seat;
import models.Show;

public class BasePricing implements IPricingStrategy {
    @Override
    public double calculatePrice(Seat seat, Show show) {
        return seat.getBasePrice();
    }
}
