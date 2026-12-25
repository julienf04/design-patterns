package decorator.bedDecorator;

import decorator.Sleepable;
import decorator.Character;

public abstract class BedDecoratorBase implements Sleepable {
    Sleepable wrappee;

    public BedDecoratorBase(Sleepable wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void Sleep(Character character) {
        wrappee.Sleep(character);
    }
}
