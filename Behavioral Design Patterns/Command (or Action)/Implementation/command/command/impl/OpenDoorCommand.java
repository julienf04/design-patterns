package command.command.impl;

import command.command.Command;
import command.extras.Door;

public class OpenDoorCommand implements Command {
    Door door;

    public OpenDoorCommand(Door door) {
        this.door = door;
    }

    @Override
    public void Execute() {
        System.out.println("In command, opening door");
        door.Open();
    }
}
