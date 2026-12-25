package chainOfResponsibility.component.concreteComponents;

import chainOfResponsibility.component.Component;

public class ScrollComponent extends Component {
    Boolean canScroll;

    public ScrollComponent(ContainerComponent container) {
        super(container);
        canScroll = true;
    }

    @Override
    public void OnClickHold() {
        if (CanScroll()) {
            System.out.println("Hello, I'm scrolling in the ScrollComponent");
        }
        else {
            System.out.println("Here in ScrollComponent, delegating the OnClickHold to my parent/super");
            super.OnClickHold();
        }
    }

    public Boolean CanScroll() {
        return canScroll;
    }

    public void CanScroll(Boolean canScroll) {
        this.canScroll = canScroll;
    }
}
