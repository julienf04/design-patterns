package factory.block.impl;

import factory.block.Block;

public class StoneBlock implements Block {
    @Override
    public void Render() {
        System.out.println("Rendering stone block");
    }
}
