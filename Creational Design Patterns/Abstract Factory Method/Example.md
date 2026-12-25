### Example description:

We want to create a website where you can buy clothes.
We have the following types of clothing according to style:
- Modern
- Cowboy
- Aesthetic

Also, we have the following clothing items available in all
styles. Each cloth can be bought:
- T-shirt
- Pants
- Sneaker

We have branches that only sell cloths of one style:
- Modern branches
- Cowboy branches
- Aesthetic branches

We want to provide a clean way to instantiate the right
cloth style depending on the branch, but using the same interface.
Using the Abstract Factory Method might be a good idea, because
we want to create a lot of objects based on a lot of types.