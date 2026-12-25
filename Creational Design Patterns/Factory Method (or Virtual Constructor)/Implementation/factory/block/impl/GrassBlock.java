package factory.block.impl;

import factory.block.Block;

public class GrassBlock implements Block {
    @Override
    public void Render() {
        System.out.println("Rendering grass block");
    }
}
