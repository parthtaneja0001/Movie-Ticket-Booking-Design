package strategies;

import models.Seat;
import models.Show;

public interface IPricingStrategy {
    double calculatePrice(Seat seat, Show show);
}
