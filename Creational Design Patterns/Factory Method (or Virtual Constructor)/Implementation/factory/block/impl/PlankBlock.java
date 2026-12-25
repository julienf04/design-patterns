package factory.block.impl;

import factory.block.Block;

public class PlankBlock implements Block {
    @Override
    public void Render() {
        System.out.println("Rendering plank block");
    }
}
