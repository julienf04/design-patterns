package singleton;

public class App {
    public static void main(String[] args) {
        Position pos = new Position(1.23, 5.43, 8.9);
        Rotation rot = new Rotation(0.4, 0.3, 0.75, 0.123);

        Animal animal = World.getInstance().spawnAnimal(pos, rot);

        animal.Walk();
    }
}
