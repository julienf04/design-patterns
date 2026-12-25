package chainOfResponsibility.component.concreteComponents;

import chainOfResponsibility.component.Component;
import java.util.ArrayList;
import java.util.List;

public abstract class ContainerComponent extends Component {
    List<Component> children;

    public ContainerComponent(ContainerComponent container) {
        super(container);
        children = new ArrayList<>();
    }

    public void AddChild(Component child) {
        children.add(child);
    }

    public void RemoveChild(Component child) {
        children.remove(child);
    }

    public List<Component> GetChildren() {
        return children;
    }
}
