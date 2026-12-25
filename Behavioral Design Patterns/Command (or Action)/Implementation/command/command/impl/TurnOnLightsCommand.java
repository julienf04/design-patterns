package command.command.impl;

import command.command.Command;
import command.extras.Light;
import java.util.List;

public class TurnOnLightsCommand implements Command {
    List<Light> lights;

    public TurnOnLightsCommand(List<Light> lights) {
        this.lights = lights;
    }

    @Override
    public void Execute() {
        System.out.println("In command, turning on lights");
        lights.forEach(Light::TurnOn);
    }
}
