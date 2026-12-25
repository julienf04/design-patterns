package decorator.bedDecorator.impl;

import decorator.Sleepable;
import decorator.Character;
import decorator.bedDecorator.BedDecoratorBase;

public class BedPerfumeDecorator extends BedDecoratorBase {

    public BedPerfumeDecorator(Sleepable wrappee) {
        super(wrappee);
    }

    public void Sleep(Character character) {
        super.Sleep(character);
        System.out.println("Perfuming " + character.GetName());
    }
}
