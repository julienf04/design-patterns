package mediator.mediator.impl;

import mediator.aihistory.AIHistory;
import mediator.component.Component;
import mediator.component.impl.Button;
import mediator.component.impl.TextField;
import mediator.mediator.Mediator;

public class Fridge implements Mediator {
    Button turnOnOff;
    Button getFood;
    Button getLiquids;
    TextField askAI;
    Button ok;
    Button cancel;
    Button getAIHistory;
    Button selfdestruction;
    AIHistory history;
    boolean isOn;

    public Fridge() {
        // The Fridge manage the lifecycle of the components
        turnOnOff = new Button(this);
        getFood = new Button(this);
        getLiquids = new Button(this);
        askAI = new TextField(this);
        ok = new Button(this);
        cancel = new Button(this);
        getAIHistory = new Button(this);
        selfdestruction = new Button(this);
        history = new AIHistory();
        isOn = false;
    }

    @Override
    public void Notify(Component sender) {
        if (sender == turnOnOff) {
            ReactOnTurnOnOff();
        }
        else if (sender == getFood) {
            ReactOnGetFood();
        }
        else if (sender == getLiquids) {
            ReactOnGetLiquids();
        }
        else if (sender == askAI) {
            ReactOnAskAI();
        }
        else if (sender == ok) {
            ReactOnOk();
        }
        else if (sender == cancel) {
            ReactOnCancel();
        }
        else if (sender == getAIHistory) {
            ReactOnGetAIHistory();
        }
        else if (sender == selfdestruction) {
            ReactOnSelfdestruction();
        }
    }

    // Turn the fridge on if it's off. Turn the fridge off if it's on.
    void ReactOnTurnOnOff() {
        if (isOn) {
            TurnOff();
        }
        else {
            TurnOn();
        }
        System.out.println("Turning on or off the fridge");
    }

    // Get the number of each food in the fridge. If the fridge is turned off, then turn on first.
    void ReactOnGetFood() {
        if (!isOn) {
            TurnOn();
        }
        System.out.println("Getting food");
    }

    // Get the number of each liquid in the fridge (water, soda, etc.).
    // If the fridge is turned off, then turn on first.
    void ReactOnGetLiquids() {
        if (!isOn) {
            TurnOn();
        }
        System.out.println("Getting liquids");
    }

    // Ask an AI about the fridge itself or the elements in it.
    // The fridge has a keyboard to write the prompt.
    // If the fridge is turned off, then turn on first.
    void ReactOnAskAI() {
        if (!isOn) {
            TurnOn();
        }
        System.out.println("Writing the text to the AI (a character is pressed)");
    }

    // Send the request to the AI if the text field ask AI contains text.
    void ReactOnOk() {
        if (askAI.HasText()) {
            System.out.println("Sending request to the AI.");
        }
    }

    // Delete the text of the Text field ask AI.
    void ReactOnCancel() {
        askAI.ClearText();
    }

    // Get the history of the questions asked the AI and their answers.
    void ReactOnGetAIHistory() {
        System.out.println("Getting AI History");
        // return history.GetHistory()
    }

    // The fridge do a little explosion and stops working forever.
    // Yes, it's an absolutely shit, but why not?
    // If the fridge is turned off, then turn on first.
    // Before the explosion, first cancel the text field
    // ask AI and clear the history of AI.
    void ReactOnSelfdestruction() {
        if (!isOn) {
            TurnOn();
        }
        askAI.ClearText();
        history.Clear();
        System.out.println("Getting Self Destruction, EXPLOOOOSIIIIOOOOOONNNNNN KABOOOMMMMM");
    }

    void TurnOn() {
        isOn = true;
    }
    void TurnOff() {
        isOn = false;
    }

    public Button GetTurnOnOff() {
        return turnOnOff;
    }

    public Button GetFood() {
        return getFood;
    }

    public Button GetLiquids() {
        return getLiquids;
    }

    public TextField GetAskAI() {
        return askAI;
    }

    public Button GetOk() {
        return ok;
    }
    public Button GetCancel() {
        return cancel;
    }

    public Button GetAIHistory() {
        return getAIHistory;
    }

    public Button GetSelfdestruction() {
        return selfdestruction;
    }
}
