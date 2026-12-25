### Example description:

Your creating an app. This app can control some features of your
house. For example, the app can turn your lights on,
turn them off, open doors, close doors, etc.

In this first app approach, you need to implement the following
features:
- Turn a single light on
- Turn a single light off
- Turn all lights on
- Turn all lights off
- Open a single door
- Close a single door

The GUI has buttons and shortcuts where each button/shortcut
does one of the actions above.

It's advisable that the GUI be decoupled from the business logic.
A good way to do this is by the Command design pattern.
The GUI is a layer of the app,
the business logic is a layer of the app,
so the Command design pattern can be a middle layer of those
both layers to decouple them.