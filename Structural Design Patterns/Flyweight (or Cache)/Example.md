Example description:
You're programming a 2D game. A lot of explosions are spawned
in this game, A LOT!!! Explosions have:
- The position (Vector2)
- The color (Color)
- The texture (Texture)
- The animation (Animation)

A explosion can be spawned in any moment and place.

You decide to program a simple Explosion class with the attributes
(we'll call them "state") and a method Draw to draw the object
in the screen.

You build your game and play it. After a few minutes, it crashed.
- Oh my fucking god! What happened!!???!?
You realize that the reason of the crash is that the RAM ran out
due to the number of explosions.

So you decide to use the Flyweight pattern to save a lot of RAM,
preventing the game from crashing.