package abstractFactory.sneaker.impl;

import abstractFactory.sneaker.Sneaker;

public class CowboySneaker implements Sneaker {
    @Override
    public void Buy() {
        System.out.println("Buying cowboy sneaker");
    }
}
