package mediator.component.impl;

import mediator.component.Component;
import mediator.mediator.Mediator;

public class TextField extends Component {

    String text;

    public TextField(Mediator mediator) {
        super(mediator);
        text = "";
    }

    @Override
    public void OnInteraction() {
        System.out.println("From TextField notifying the mediator that I'm being interacted");
        super.OnInteraction();
    }

    public boolean HasText() {
        return !text.isEmpty();
    }

    public void ClearText() {
        text = "";
    }

    // Extra features/implementations
}
