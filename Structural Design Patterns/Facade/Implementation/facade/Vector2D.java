package facade;

public class Vector2D {
    Double X;
    Double Y;

    public Vector2D(Double x, Double y) {
        this.X = x;
        this.Y = y;
    }

    public static Vector2D Zero() {
        return new Vector2D(0.0, 0.0);
    }

    @Override
    public String toString() {
        return X + ", " + Y;
    }
}
