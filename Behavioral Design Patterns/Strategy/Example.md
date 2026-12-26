### Example description:

We're developing an online store. When a customer makes a purchase, they can choose how they want to receive their order.

We have the following delivery methods:

- Standard Shipping: A base cost of \$5 plus \$1 for each kilogram of the package.
- Express Shipping: A base cost of \$10 plus \$3 for each kilogram of the package.
- Store Pickup: The customer picks up the order at the store, so there is no shipping cost.

The application must calculate the shipping cost according to the delivery method selected by the customer.

Furthermore, the customer can change the delivery method before completing the purchase.

If we implement all these calculations directly inside the ShippingCalculator class, we would need to use conditional statements to determine which calculation algorithm to execute.

For example, the CalculateCost method would need to check whether the customer selected standard shipping, express shipping, or store pickup, and execute the corresponding calculation.

As we add more delivery methods, the amount of conditional logic can grow, making the class harder to maintain and extend.

A way to solve this is by using the Strategy pattern.

We define a common ShippingStrategy interface that represents the shipping cost calculation algorithm.

Each delivery method implements this interface and provides its own calculation algorithm.

The ShippingCalculator class maintains a reference to a ShippingStrategy and delegates the cost calculation to it.

Whenever the customer changes the delivery method, we simply replace the current strategy.

This way, we can add new delivery methods without modifying the ShippingCalculator class or introducing additional conditional statements in it.