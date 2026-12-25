package decorator;

import decorator.Character;

public class Bed implements Sleepable {
    @Override
    public void Sleep(Character character) {
        System.out.println(character.GetName() + " is sleeping");
    }
}
