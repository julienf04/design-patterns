package command.command.impl;

import command.command.Command;
import command.extras.Light;
import java.util.List;

public class TurnOffLightsCommand implements Command {
    List<Light> lights;

    public TurnOffLightsCommand(List<Light> lights) {
        this.lights = lights;
    }

    @Override
    public void Execute() {
        System.out.println("In command, turning off lights");
        lights.forEach(Light::TurnOff);
    }
}
