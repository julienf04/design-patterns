### Example description:

We're developing a geometry application that works with different types of geometric shapes.

We have the following shapes:

- Circle: Defined by its radius.
- Rectangle: Defined by its width and height.
- Triangle: Defined by its three side lengths.

The application must support the following operations:

- Calculate Area: Calculate the area of a shape.
- Calculate Perimeter: Calculate the perimeter of a shape.

Furthermore, we might want to introduce additional operations in the future, such as exporting shapes, calculating their dimensions, or generating reports.

If we implement all these operations directly inside the shape classes, each time we introduce a new operation we would need to modify every existing shape class.

For example, if we want to introduce an operation that exports shapes to a file, we would need to add the corresponding method to Circle, Rectangle, and Triangle.

As the number of operations grows, the shape classes would accumulate responsibilities that aren't directly related to representing the shapes themselves.

A way to solve this is by using the Visitor pattern.

We define a ShapeVisitor interface that declares one method for each concrete shape.

Each operation is represented by a concrete visitor, which implements the ShapeVisitor interface and provides its own behavior for every shape.

We also define a Shape interface with an Accept method. Each concrete shape implements this method by calling the corresponding Visit method on the visitor.

This way, we can introduce new operations by creating new concrete visitors, without modifying the existing shape classes.