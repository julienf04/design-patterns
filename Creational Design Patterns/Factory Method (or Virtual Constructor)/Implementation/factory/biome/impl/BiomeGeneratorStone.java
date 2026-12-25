package factory.biome.impl;

import factory.biome.BiomeGenerator;
import factory.block.Block;
import factory.block.impl.StoneBlock;

public class BiomeGeneratorStone implements BiomeGenerator {
    @Override
    public Block Generate() {
        System.out.println("Generating stone block");
        return new StoneBlock();
    }
}
