package strategy;

public class StorePickup implements ShippingStrategy {

    @Override
    public double CalculateCost(double weight) {
        return 0;
    }
}