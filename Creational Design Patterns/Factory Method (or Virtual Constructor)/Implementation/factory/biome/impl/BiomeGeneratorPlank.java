package factory.biome.impl;

import factory.block.Block;
import factory.block.impl.PlankBlock;
import factory.biome.BiomeGenerator;

public class BiomeGeneratorPlank implements BiomeGenerator {
    @Override
    public Block Generate() {
        System.out.println("Generating plank block");
        return new PlankBlock();
    }
}
