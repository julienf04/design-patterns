package strategy;

public class App {

    public static void main(String[] args) {

        // Package weight in kilograms.
        double packageWeight = 2;

        // Create the shipping calculator with Standard Shipping.
        ShippingCalculator calculator = new ShippingCalculator(
            new StandardShipping()
        );

        // Calculate the cost using Standard Shipping.
        System.out.printf(
            "Standard Shipping: $%.2f%n",
            calculator.CalculateCost(packageWeight)
        );

        // Change the strategy to Express Shipping.
        calculator.SetStrategy(new ExpressShipping());

        // Calculate the cost using Express Shipping.
        System.out.printf(
            "Express Shipping: $%.2f%n",
            calculator.CalculateCost(packageWeight)
        );

        // Change the strategy to Store Pickup.
        calculator.SetStrategy(new StorePickup());

        // Calculate the cost using Store Pickup.
        System.out.printf(
            "Store Pickup: $%.2f%n",
            calculator.CalculateCost(packageWeight)
        );
    }
}