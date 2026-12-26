package visitor;

import java.util.Objects;

public class Rectangle implements Shape {

    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        if (!Double.isFinite(width) || width <= 0 ||
            !Double.isFinite(height) || height <= 0) {
            throw new IllegalArgumentException(
                "Width and height must be positive finite numbers."
            );
        }

        this.width = width;
        this.height = height;
    }

    public double GetWidth() {
        return width;
    }

    public double GetHeight() {
        return height;
    }

    @Override
    public double Accept(ShapeVisitor visitor) {
        return Objects.requireNonNull(visitor).Visit(this);
    }
}