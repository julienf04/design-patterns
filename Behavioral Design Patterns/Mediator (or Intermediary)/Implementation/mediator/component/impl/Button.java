package mediator.component.impl;

import mediator.component.Component;
import mediator.mediator.Mediator;

public class Button extends Component {

    public Button(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void OnInteraction() {
        System.out.println("From button notifying the mediator that I'm being interacted");
        super.OnInteraction();
    }

    // Extra features/implementations
}
