package prototype;


public class Ball implements Cloneable {

    private Integer field1;

    Ball() { }

    Ball(int field1) {
        this.field1 = field1;
    }

    Ball(Ball source) {
        super();
        this.field1 = source.field1;
    }

    @Override
    public Cloneable clone() {
        return new Ball(this);
    }

    @Override
    public String toString() {
        return field1.toString();
    }
}
