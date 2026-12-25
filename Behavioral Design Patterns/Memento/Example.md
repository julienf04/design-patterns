### Example description:

You're making a text editor. This editor has a state that represents the text
and its makeup (colors, size of text, etc.).

You have to implement a feature that allows the user to undo operations.
That means, roll back to the exact immediate previous state of the text.

For example, if the user types the following:

1) 'H'
2) 'e'
3) 'l'
4) 'l'
5) 'o'
6) '!'
7) Make the color of the text red.

Then the undo has to roll back from the last thing to the first.

To simplify this, all the state is simply a string that represents the text written.
In a real text editor, the state has a lot of more things, or even the state is
organized in separated classes.