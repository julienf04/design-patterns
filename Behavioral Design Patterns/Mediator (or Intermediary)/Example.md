### Example description:

We're programming a smart fridge. This smart fridge has
an integrated software we can use through a panel screen
with some buttons and text fields.

We have the following components:

- Button Turn OnOff: Turn the fridge on if it's off. Turn the
fridge off if it's on.

- Button GetFood: Get the number of each food in the fridge.
If the fridge is turned off, then turn on first.

- Button GetLiquids: Get the number of each liquid in the fridge
(water, soda, etc.). If the fridge is turned off, then turn on
first.

- Text field ask AI: Ask an AI about the fridge itself or the
elements in it. The fridge has a keyboard to write the prompt.
If the fridge is turned off, then turn on first.

- Button Ok: Send the request to the AI if the text field ask AI
contains text.

- Button Cancel: Delete the text of the Text field ask AI.

- Button Get the history of AI: Get the history of the questions
asked the AI and their answers.

- Button Self-destruction: The fridge do a little explosion and
stops working forever. Yes, it's an absolutely shit, but why not?
If the fridge is turned off, then turn on first.
Before the explosion, first cancel the text field ask AI and clear
the history of AI.


If we analyze the dependencies between the components mentioned
above, we can realize they call each other a lot of times.
The business logic is scattered along a lot of components. It's
hard to maintain, because we don't know where the rules are
if we're looking for a specific one.

A way to solve this is by using the Mediator pattern. We centralize
the business logic in a simple Mediator class. This way we can
reuse the components too, because they're not coupled to the
business logic, they just work as components notifying when
they are interacted.