package visitor;

import java.util.Objects;

public class Triangle implements Shape {

    private final double sideA;
    private final double sideB;
    private final double sideC;

    public Triangle(double sideA, double sideB, double sideC) {
        if (!Double.isFinite(sideA) || sideA <= 0 ||
            !Double.isFinite(sideB) || sideB <= 0 ||
            !Double.isFinite(sideC) || sideC <= 0) {
            throw new IllegalArgumentException(
                "Triangle sides must be positive finite numbers."
            );
        }

        if (sideA + sideB <= sideC ||
            sideA + sideC <= sideB ||
            sideB + sideC <= sideA) {
            throw new IllegalArgumentException(
                "The given sides cannot form a valid triangle."
            );
        }

        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    public double GetSideA() {
        return sideA;
    }

    public double GetSideB() {
        return sideB;
    }

    public double GetSideC() {
        return sideC;
    }

    @Override
    public double Accept(ShapeVisitor visitor) {
        return Objects.requireNonNull(visitor).Visit(this);
    }
}