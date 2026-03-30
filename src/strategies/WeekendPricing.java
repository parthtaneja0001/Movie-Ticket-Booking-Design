package strategies;

import models.Seat;
import models.Show;

import java.time.DayOfWeek;

public class WeekendPricing implements IPricingStrategy {
    private final double multiplier;

    public WeekendPricing(double multiplier) {
        this.multiplier = multiplier;
    }

    @Override
    public double calculatePrice(Seat seat, Show show) {
        DayOfWeek day = show.getStartTime().getDayOfWeek();
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            return seat.getBasePrice() * multiplier;
        }
        return seat.getBasePrice();
    }
}
