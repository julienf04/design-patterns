package decorator.bedDecorator.impl;

import decorator.Sleepable;
import decorator.Character;
import decorator.bedDecorator.BedDecoratorBase;

public class BedTemperatureDecorator extends BedDecoratorBase {
    public BedTemperatureDecorator(Sleepable wrappee) {
        super(wrappee);
    }


    public void Sleep(Character character) {
        super.Sleep(character);
        System.out.println("Regulating the temperature of " + character.GetName());
    }
}
