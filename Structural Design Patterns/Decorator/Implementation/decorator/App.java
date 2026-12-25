package decorator;

import decorator.bedDecorator.impl.*;

public class App {
    public static void main(String[] args) {
        Character mainCharacter = new Character("Julian");


        Sleepable bed = new Bed();
        // Main character sleep...
        bed.Sleep(mainCharacter);

        // Buying the temperature upgrade
        System.out.println("Main character bought the temperature upgrade for the bed");
        bed = new BedTemperatureDecorator(bed);
        // Main character sleep...
        bed.Sleep(mainCharacter);

        // Buying the perfume upgrade
        System.out.println("Main character bought the perfume upgrade for the bed");
        bed = new BedPerfumeDecorator(bed);
        // Main character sleep...
        bed.Sleep(mainCharacter);

        // Buying the massages upgrade
        System.out.println("Main character bought the massages upgrade for the bed");
        bed = new BedMassagesDecorator(bed);
        // Main character sleep...
        bed.Sleep(mainCharacter);


    }
}
