package chainOfResponsibility.component.concreteComponents.concreteContainers;

import chainOfResponsibility.component.concreteComponents.ContainerComponent;

public class InfiniteSpaceComponent extends ContainerComponent {
    Boolean canMoveAround;

    public InfiniteSpaceComponent(ContainerComponent container) {
        super(container);
        canMoveAround = true;
    }

    @Override
    public void OnClickHold() {
        if (CanMoveAround()) {
            System.out.println("Hello, I'm moving around in the infinite space.");
        }
        else {
            System.out.println("Here in InfiniteSpaceComponent, delegating the OnClickHold to my parent/super");
            super.OnClickHold();
        }
    }

    public Boolean CanMoveAround() {
        return canMoveAround;
    }

    public void CanMoveAround(Boolean canMoveAround) {
        this.canMoveAround = canMoveAround;
    }
}
