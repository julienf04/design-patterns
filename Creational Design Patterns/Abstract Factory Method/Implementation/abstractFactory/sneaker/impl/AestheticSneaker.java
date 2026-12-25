package abstractFactory.sneaker.impl;

import abstractFactory.sneaker.Sneaker;

public class AestheticSneaker implements Sneaker {
    @Override
    public void Buy() {
        System.out.println("Buying aesthetic sneaker");
    }
}
