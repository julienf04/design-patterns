package visitor;

import java.util.Objects;

public class Circle implements Shape {

    private final double radius;

    public Circle(double radius) {
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException(
                "Radius must be a positive finite number."
            );
        }

        this.radius = radius;
    }

    public double GetRadius() {
        return radius;
    }

    @Override
    public double Accept(ShapeVisitor visitor) {
        return Objects.requireNonNull(visitor).Visit(this);
    }
}