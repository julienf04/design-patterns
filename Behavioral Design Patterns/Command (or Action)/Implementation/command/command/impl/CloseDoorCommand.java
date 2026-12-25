package command.command.impl;

import command.command.Command;
import command.extras.Door;

public class CloseDoorCommand implements Command {
    Door door;

    public  CloseDoorCommand(Door door) {
        this.door = door;
    }

    @Override
    public void Execute() {
        System.out.println("In command, closing door");
        door.Close();
    }
}
