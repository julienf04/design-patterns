package visitor;

public class AreaVisitor implements ShapeVisitor {

    @Override
    public double Visit(Circle circle) {
        double radius = circle.GetRadius();

        return Math.PI * radius * radius;
    }

    @Override
    public double Visit(Rectangle rectangle) {
        return rectangle.GetWidth() * rectangle.GetHeight();
    }

    @Override
    public double Visit(Triangle triangle) {
        double a = triangle.GetSideA();
        double b = triangle.GetSideB();
        double c = triangle.GetSideC();

        // Heron's formula.
        double semiPerimeter = (a + b + c) / 2;

        return Math.sqrt(
            semiPerimeter *
                (semiPerimeter - a) *
                (semiPerimeter - b) *
                (semiPerimeter - c)
        );
    }
}