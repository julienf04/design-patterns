package abstractFactory.pants.impl;

import abstractFactory.pants.Pants;

public class CowboyPants implements Pants {
    @Override
    public void Buy() {
        System.out.println("Buying cowboy pants");
    }
}
