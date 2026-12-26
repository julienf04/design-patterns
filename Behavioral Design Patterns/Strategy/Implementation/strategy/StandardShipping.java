package strategy;

public class StandardShipping implements ShippingStrategy {

    @Override
    public double CalculateCost(double weight) {
        return 5 + weight * 1;
    }
}