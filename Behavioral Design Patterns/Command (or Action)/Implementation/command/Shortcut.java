package command;

import command.command.Command;

public class Shortcut {
    Command command;

    public Shortcut(Command command) {
        this.command = command;
    }

    public void OnPress() {
        System.out.println("The user is pressing the shortcut, executing the command");
        command.Execute();
    }

    public void SetCommand(Command command) {
        this.command = command;
    }
}
