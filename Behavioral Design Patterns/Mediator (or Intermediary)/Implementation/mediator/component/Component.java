package mediator.component;

import mediator.mediator.Mediator;

public abstract class Component {
    protected Mediator mediator;

    public Component(Mediator mediator) {
        this.mediator = mediator;
    }

    public void OnInteraction() {
        mediator.Notify(this);
    }
}
