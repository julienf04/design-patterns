package flyweight;

public class ExplosionFlyweight {
    Texture texture;
    Animation animation;

    public ExplosionFlyweight(Texture texture, Animation animation) {
        this.texture = texture;
        this.animation = animation;
    }

    public void Draw(Vector2D position, Color color) {
        System.out.format("Here in the explosion flyweight drawing the explosion");
    }

    public Boolean Equals(Texture texture, Animation animation) {
        return this.texture == texture && this.animation == animation;
    }
}
