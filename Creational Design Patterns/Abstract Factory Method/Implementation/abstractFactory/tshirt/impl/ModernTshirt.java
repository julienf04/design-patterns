package abstractFactory.tshirt.impl;

import abstractFactory.tshirt.Tshirt;

public class ModernTshirt implements Tshirt {
    @Override
    public void Buy() {
        System.out.println("Buying modern t-shirt");
    }
}
