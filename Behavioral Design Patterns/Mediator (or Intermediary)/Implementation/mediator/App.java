package mediator;

import mediator.mediator.impl.Fridge;

public class App {
    public static void main(String[] args) {
        // Creating the Fridge
        Fridge fridge = new Fridge();

        // Oh, the user pressed the button to turn on the fridge (it's turned off)
        fridge.Notify(fridge.GetTurnOnOff());

        // The user pressed the button to get the food
        fridge.Notify(fridge.GetFood());

        // The user pressed the button to get the liquids
        fridge.Notify(fridge.GetLiquids());

        // The user is writing to ask AI
        fridge.Notify(fridge.GetAskAI());

        // The user pressed the Ok button to send the question to the AI
        fridge.Notify(fridge.GetOk());

        // The user pressed the button to cancel the text to ask the AI
        fridge.Notify(fridge.GetCancel());

        // The user pressed the button to get the history of the AI questions/answers
        fridge.Notify(fridge.GetAIHistory());

        // The user pressed the button to destroy the fridge. The user wants a huge explosion KBOM
        fridge.Notify(fridge.GetSelfdestruction());
    }
}
