package abstractFactory.tshirt.impl;

import abstractFactory.tshirt.Tshirt;

public class AestheticTshirt implements Tshirt {
    @Override
    public void Buy() {
        System.out.println("Buying aesthetic t-shirt");
    }
}
