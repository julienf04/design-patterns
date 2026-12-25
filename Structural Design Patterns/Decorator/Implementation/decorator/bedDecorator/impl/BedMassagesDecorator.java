package decorator.bedDecorator.impl;

import decorator.Sleepable;
import decorator.Character;
import decorator.bedDecorator.BedDecoratorBase;

public class BedMassagesDecorator extends BedDecoratorBase {
    public BedMassagesDecorator(Sleepable wrappee) {
        super(wrappee);
    }

    public void Sleep(Character character) {
        super.Sleep(character);
        System.out.println("Massaging " + character.GetName());
    }
}
