package flyweight;

public class Explosion {
    Vector2D position;
    Color color;
    ExplosionFlyweight flyweight;

    public Explosion(Texture texture, Animation animation, Vector2D position, Color color) {
        this.position = position;
        this.color = color;
        this.flyweight = ExplosionFactory.GetFlyweight(texture, animation);
    }

    public void Draw() {
        flyweight.Draw(position, color);
    }
}
