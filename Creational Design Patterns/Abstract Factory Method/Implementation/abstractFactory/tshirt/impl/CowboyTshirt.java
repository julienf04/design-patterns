package abstractFactory.tshirt.impl;

import abstractFactory.tshirt.Tshirt;

public class CowboyTshirt implements Tshirt {
    @Override
    public void Buy() {
        System.out.println("Buying cowboy t-shirt");
    }
}
