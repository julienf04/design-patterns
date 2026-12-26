package strategy;

import java.util.Objects;

public class ShippingCalculator {

    private ShippingStrategy strategy;

    public ShippingCalculator(ShippingStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public void SetStrategy(ShippingStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public double CalculateCost(double weight) {
        if (!Double.isFinite(weight) || weight < 0) {
            throw new IllegalArgumentException(
                "Package weight must be a non-negative finite number."
            );
        }

        return strategy.CalculateCost(weight);
    }
}