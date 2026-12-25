package command;

import command.command.Command;
import command.command.impl.*;
import command.extras.Door;
import command.extras.Light;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // Creating lights and doors
        Light light1 = new Light();
        Light light2 = new Light();
        Light light3 = new Light();
        Door door = new Door();

        // Creating commands
        List<Light> lights = new ArrayList<Light>();
        lights.add(light1);
        lights.add(light2);
        lights.add(light3);

        Command turnOnLightsCommandExample = new TurnOnLightsCommand(lights);
        Command turnOffLightsCommandExample = new TurnOffLightsCommand(lights);
        Command openDoorExample = new OpenDoorCommand(door);
        Command closeDoorExample = new CloseDoorCommand(door);

        // Creating buttons and shortcuts
        Button button1 = new Button(turnOnLightsCommandExample);
        Button button2 = new  Button(turnOffLightsCommandExample);
        Button button3 =  new  Button(openDoorExample);
        Button button4 =  new  Button(closeDoorExample);

        Shortcut shortcut1 =  new Shortcut(turnOnLightsCommandExample);
        Shortcut shortcut2 = new  Shortcut(turnOffLightsCommandExample);
        Shortcut shortcut3 = new   Shortcut(openDoorExample);
        Shortcut shortcut4 = new Shortcut(closeDoorExample);

        // When the buttons and shortcuts are pressed
        button1.Press();
        button2.Press();
        button3.Press();
        button4.Press();

        shortcut1.OnPress();
        shortcut2.OnPress();
        shortcut3.OnPress();
        shortcut4.OnPress();
    }
}
