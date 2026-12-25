package abstractFactory.pants.impl;

import abstractFactory.pants.Pants;

public class ModernPants implements Pants {
    @Override
    public void Buy() {
        System.out.println("Buying modern pants");
    }
}
