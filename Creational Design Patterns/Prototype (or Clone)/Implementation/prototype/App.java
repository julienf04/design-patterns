package prototype;

public class App {
    public static void main(String[] args) {
        Machine machine = new Machine();

        Ball ball = new Ball(15);

        Cloneable clonedBall = machine.clone(ball);

        System.out.println(ball);
        System.out.println(clonedBall);
    }
}
