package flyweight;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class App {
    public static void main(String[] args) {
        // Instantiate a loooot of explosions in a random position and with a random color.
        // The texture and animation will be the same, although there could be several
        // textures and colors without any problem.

        Integer numberOfExplosions = 1_000_000;
        Random rand = new Random();
        Texture texture = new Texture();
        Animation animation = new Animation();
        List<Explosion> explosions = new ArrayList<>();

        for (int i = 0; i < numberOfExplosions; i++) {
            // Position
            Vector2D pos = new Vector2D(rand.nextDouble(), rand.nextDouble());

            byte[] randBytes = new byte[3];
            rand.nextBytes(randBytes);

            // Color
            Color color = new Color(randBytes[0], randBytes[1], randBytes[2], rand.nextDouble(0.0, 1.0));

            // Explosion
            Explosion expl = new Explosion(texture, animation, pos, color);
            explosions.add(expl);
        }

        System.out.println("Finished ;)");
    }
}
