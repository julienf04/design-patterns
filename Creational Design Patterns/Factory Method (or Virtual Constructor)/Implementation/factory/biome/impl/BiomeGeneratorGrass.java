package factory.biome.impl;

import factory.biome.BiomeGenerator;
import factory.block.Block;
import factory.block.impl.GrassBlock;

public class BiomeGeneratorGrass implements BiomeGenerator {
    @Override
    public Block Generate() {
        System.out.println("Generating grass block");
        return new GrassBlock();
    }
}
