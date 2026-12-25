package singleton;

public class World {
    private static World instance;

    private World() { }

    public static World getInstance() {
        if (instance == null) {
            instance = new World();
        }
        return instance;
    }


    Animal spawnAnimal(Position pos, Rotation rot) {
        Animal a = new Animal();
        a.SetPosition(pos);
        a.SetRotation(rot);

        System.out.println("World spawned animal!!!");
        return a;
    }
}
