package chainOfResponsibility.component.concreteComponents;

import chainOfResponsibility.component.Component;

public class DrawingComponent extends Component {
    Boolean canDraw;

    public DrawingComponent(ContainerComponent container) {
        super(container);
        canDraw = true;
    }

    @Override
    public void OnClickHold() {
        if (CanDraw()) {
            System.out.println("Hello, I'm drawingggg in the DrawingComponent");
        }
        else {
            System.out.println("Here in DrawingComponent, delegating the OnClickHold to my parent/super");
            super.OnClickHold();
        }
    }

    public Boolean CanDraw() {
        return canDraw;
    }

    public void CanDraw(Boolean canDraw) {
        this.canDraw = canDraw;
    }
}
