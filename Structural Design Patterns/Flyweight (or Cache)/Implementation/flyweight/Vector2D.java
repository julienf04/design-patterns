package flyweight;

public class Vector2D {
    Double X;
    Double Y;

    public Vector2D(Double x, Double y) {
        this.X = x;
        this.Y = y;
    }

    public static facade.Vector2D Zero() {
        return new facade.Vector2D(0.0, 0.0);
    }

    @Override
    public String toString() {
        return X + ", " + Y;
    }
}
