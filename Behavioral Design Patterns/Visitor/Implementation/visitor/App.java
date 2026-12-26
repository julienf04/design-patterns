package visitor;

import java.util.List;

public class App {

    public static void main(String[] args) {

        // Create the shapes.
        List<Shape> shapes = List.of(
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 4, 5)
        );

        // Create the Visitors.
        ShapeVisitor areaVisitor = new AreaVisitor();
        ShapeVisitor perimeterVisitor = new PerimeterVisitor();

        // Execute both operations on every shape.
        for (Shape shape : shapes) {

            double area = shape.Accept(areaVisitor);
            double perimeter = shape.Accept(perimeterVisitor);

            System.out.printf("Area: %.2f%n", area);
            System.out.printf("Perimeter: %.2f%n", perimeter);

            System.out.println();
        }
    }
}