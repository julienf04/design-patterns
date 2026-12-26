package strategy;

public class ExpressShipping implements ShippingStrategy {

    @Override
    public double CalculateCost(double weight) {
        return 10 + weight * 3;
    }
}