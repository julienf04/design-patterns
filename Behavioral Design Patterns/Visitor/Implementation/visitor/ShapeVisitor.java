package visitor;

public interface ShapeVisitor {

    double Visit(Circle circle);

    double Visit(Rectangle rectangle);

    double Visit(Triangle triangle);
}