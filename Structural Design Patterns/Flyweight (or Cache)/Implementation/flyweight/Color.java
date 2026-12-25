package flyweight;

public class Color {
    Byte r;
    Byte g;
    Byte b;
    Double a;

    public Color(Byte r, Byte g, Byte b, Double a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a <= 0.0 ? 0.0 : a >= 1.0 ? 1.0 : a;
    }
}
