package visitor;

public class PerimeterVisitor implements ShapeVisitor {

    @Override
    public double Visit(Circle circle) {
        return 2 * Math.PI * circle.GetRadius();
    }

    @Override
    public double Visit(Rectangle rectangle) {
        return 2 * (rectangle.GetWidth() + rectangle.GetHeight());
    }

    @Override
    public double Visit(Triangle triangle) {
        return triangle.GetSideA() +
            triangle.GetSideB() +
            triangle.GetSideC();
    }
}