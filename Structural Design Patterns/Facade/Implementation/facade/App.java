package facade;

public class App {
    public static void main(String[] args) {
        Physics physics = new Physics();

        Vector2D initPosition = new Vector2D(12.5, 53.8);
        Vector2D initVelocity = new Vector2D(75.1, 39.4);
        Double floor = 5.0;

        Vector2D endPosition = physics.CalcualteEndPosition(initPosition, initVelocity, floor);

        System.out.println("The end position is: " + endPosition);
    }
}
