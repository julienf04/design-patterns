package chainOfResponsibility;

import chainOfResponsibility.component.concreteComponents.ScrollComponent;
import chainOfResponsibility.component.concreteComponents.concreteContainers.InfiniteSpaceComponent;

public class App {
    public static void main(String[] args) {
        // Example 1:
        // An example with the initial infinite space -> a ScrollComponent that can
        // scroll
        System.out.println("----- Start: Example 1 -----");
        Example1();
        System.out.println("----- End: Example 1 -----");

        // Example 2:
        // An example with the initial infinite space -> a ScrollComponent that can't
        // scroll now, and the component can move
        System.out.println("----- Start: Example 2 -----");
        Example2();
        System.out.println("----- End: Example 2 -----");

        // Example 3:
        // An example with the initial infinite space -> a ScrollComponent that can't
        // scroll now, and the component that can't move now.
        System.out.println("----- Start: Example 3 -----");
        Example3();
        System.out.println("----- End: Example 3 -----");

        // Example 4:
        // An example with the initial infinite space -> a ScrollComponent that can't
        // scroll now, the component that can't move now, and the initial infinite space
        // can't move around now and can't move their component.
        // In short. No one can resolve the OnClickHold.
        System.out.println("----- Start: Example 4 -----");
        Example4();
        System.out.println("----- End: Example 4 -----");
    }

    // An example with the initial infinite space -> a ScrollComponent that can
    // scroll
    static void Example1() {
        InfiniteSpaceComponent initInfiniteSpace = new InfiniteSpaceComponent(null);
        ScrollComponent scrollComponent = new ScrollComponent(initInfiniteSpace);
        initInfiniteSpace.AddChild(scrollComponent);
        scrollComponent.OnClickHold();
    }

    // An example with the initial infinite space -> a ScrollComponent that can't
    // scroll now, and the component can move
    static void Example2() {
        InfiniteSpaceComponent initInfiniteSpace = new InfiniteSpaceComponent(null);
        ScrollComponent scrollComponent = new ScrollComponent(initInfiniteSpace);
        scrollComponent.CanScroll(false);
        initInfiniteSpace.AddChild(scrollComponent);
        scrollComponent.OnClickHold();
    }

    // An example with the initial infinite space -> a ScrollComponent that can't
    // scroll now, and the component that can't move now.
    static void Example3() {
        InfiniteSpaceComponent initInfiniteSpace = new InfiniteSpaceComponent(null);
        ScrollComponent scrollComponent = new ScrollComponent(initInfiniteSpace);
        initInfiniteSpace.AddChild(scrollComponent);
        scrollComponent.CanScroll(false);
        scrollComponent.CanMove(false);
        scrollComponent.OnClickHold();
    }

    // An example with the initial infinite space -> a ScrollComponent that can't
    // scroll now, the component that can't move now, and the initial infinite space
    // can't move around now and can't move their component.
    // In short. No one can resolve the OnClickHold.
    static void Example4() {
        InfiniteSpaceComponent initInfiniteSpace = new InfiniteSpaceComponent(null);
        ScrollComponent scrollComponent = new ScrollComponent(initInfiniteSpace);
        initInfiniteSpace.AddChild(scrollComponent);
        scrollComponent.CanScroll(false);
        scrollComponent.CanMove(false);
        initInfiniteSpace.CanMoveAround(false);
        initInfiniteSpace.CanMove(false);
        scrollComponent.OnClickHold();
    }
}
