package abstractFactory.sneaker.impl;

import abstractFactory.sneaker.Sneaker;

public class ModernSneaker implements Sneaker {
    @Override
    public void Buy() {
        System.out.println("Buying modern sneaker");
    }
}
