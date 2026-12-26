### Example description:

We're programming a system that prepares hot beverages.

The system must be able to prepare different beverages, such as tea and coffee.

Although these beverages have different preparation details, they follow the same general preparation process:

1. Boil water.
2. Brew the beverage.
3. Pour the beverage into a cup.
4. Add condiments.

The steps that vary depending on the beverage are:

- Brew: Tea needs to be steeped, while coffee needs to be brewed using a coffee filter.
- Add condiments: Tea receives lemon, while coffee receives sugar and milk.

The other steps are the same for every beverage.

If we implement the entire preparation process independently in each beverage class, we would duplicate the code for boiling water and pouring the beverage into a cup.

This creates unnecessary code duplication. If we need to modify a common step, we might have to modify several classes.

A way to solve this is by using the Template Method pattern.

We create an abstract Beverage class that defines the general preparation algorithm in a method named PrepareBeverage.

This method establishes the order in which the preparation steps must be executed.

The steps that are common to every beverage are implemented directly in the Beverage class.

The steps that vary are defined as abstract methods. Each concrete class implements those methods according to its specific preparation requirements.

This way, we reuse the common preparation logic and allow subclasses to customize specific steps without changing the overall algorithm.