package factory;

import factory.biome.BiomeGenerator;
import factory.biome.impl.*;
import factory.block.Block;

public class App {
    public static void main(String[] args) {

        // If we need to instantiate a generator that generates grass blocks:
        BiomeGenerator generator = new BiomeGeneratorGrass();

        // If we need to instantiate a generator that generates stone blocks:
        // BiomeGenerator generator = new BiomeGeneratorStone();

        // If we need to instantiate a generator that generates plank blocks:
        // BiomeGenerator generator = new BiomeGeneratorPlank();


        // Then, just generate the blocks regardless of the type
        Block block1 = generator.Generate();
        block1.Render();
    }
}
