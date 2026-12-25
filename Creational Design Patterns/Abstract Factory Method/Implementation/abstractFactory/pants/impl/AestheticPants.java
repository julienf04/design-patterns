package abstractFactory.pants.impl;

import abstractFactory.pants.Pants;

public class AestheticPants implements Pants {
    @Override
    public void Buy() {
        System.out.println("Buying aesthetic pants");
    }
}
