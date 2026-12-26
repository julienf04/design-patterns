package visitor;

public interface Shape {

    double Accept(ShapeVisitor visitor);
}