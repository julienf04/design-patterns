### Example description:

You're creating a GUI app. This app is a diagramming tool with
GUI capabilities.
You can move around an infinite blank space
by holding down the mouse click and moving it.

This diagramming tool has a lot of components
(rectangles and stuff) that you can move
by dragging and dropping them holding the mouse click.

Also, there are some components that have special behaviors.
For example, there's a scroll component that moves the scroll bar
when the mouse click is held on it.
Another example is a drawing component. The drawing component
draws based on the mouse position when the click is held.

The components have a boolean field that enables or disables
their click holding behavior.
If it's enabled, the component can execute its behavior;
if it's not, it can't

The behavior to be executed will proceed from the most specific
to the most general:

#### MOST GENERAL

- The infinite blank space (Move around it)
- Component (Move the component)
- ScrollComponent, DrawingComponent, ... (Special behavior)

#### MOST SPECIFIC

The infinite blank space is also a component. The infinite
blank space can contain as many components as the user wants.


So, as the infinite blank space is also a component, it would be
nice to use the Composite pattern. As the behaviors need to be
executed from the most specific to the most general based on
whether they are enabled, it would be nice to use
the Chain of Responsibility pattern.