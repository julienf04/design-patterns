package chainOfResponsibility.component;

import chainOfResponsibility.ClickHold;
import chainOfResponsibility.component.concreteComponents.ContainerComponent;

public abstract class Component implements ClickHold {
    Boolean canMove;
    ContainerComponent container;

    public Component(ContainerComponent container) {
        this.container = container;
        this.canMove = true;
    }


    @Override
    public void OnClickHold() {
        if (CanMove()) {
            System.out.println("Hello, I'm moving the component");
        }
        else if (container != null) {
            System.out.println("Delegating the OnClickHold to my container");
            container.OnClickHold();
        }
        else {
            System.out.println("We have reached the end of the chain of responsibility. " +
                "No one were capable of resolving the OnClickHold, and that's okay, " +
                "It's something expected in this example. This message is proof of that :)");
        }
    }

    public Boolean CanMove() {
        return canMove;
    }

    public void CanMove(Boolean canMove) {
        this.canMove = canMove;
    }
}
