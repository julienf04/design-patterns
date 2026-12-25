package command;

import command.command.Command;

public class Button {
    Command command;

    public Button(Command command) {
        this.command = command;
    }

    public void Press() {
        System.out.println("The user is pressing the button, executing the command");
        command.Execute();
    }

    public void SetCommand(Command command) {
        this.command = command;
    }
}
