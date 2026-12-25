package singleton;

public class Animal {
    Position position;
    Rotation rotation;

    public void SetPosition(Position pos) {
        this.position = pos;
    }

    public void SetRotation(Rotation rot) {
        this.rotation = rot;
    }

    public void Walk() {
        System.out.println("Hello! I'm walking");
    }
}
