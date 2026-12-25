package flyweight;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExplosionFactory {
    static List<ExplosionFlyweight> flyweights = new ArrayList<>();

    public static ExplosionFlyweight GetFlyweight(Texture texture, Animation animation) {
        Optional<ExplosionFlyweight> flyweight = flyweights.
            stream().
            filter(
                (e) -> e.Equals(texture, animation))
            .findFirst();

        if (flyweight.isPresent()) {
            return flyweight.get();
        }
        else {
            ExplosionFlyweight newFlyweight = new ExplosionFlyweight(texture, animation);
            flyweights.add(newFlyweight);
            return newFlyweight;
        }
    }
}
