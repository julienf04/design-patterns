### Example description:

We're programming a music player. This music player has three possible states:

- Stopped: The player isn't playing any music.

- Playing: The player is currently playing music.

- Paused: The player has paused the current music.

The user can interact with the player through three buttons:

- Play: Start playing music if the player is stopped, or resume playing if the player is paused.

- Pause: Pause the music if the player is playing.

- Stop: Stop the music, regardless of whether it's playing or paused.

We also need to consider some invalid or repeated operations:

- Playing an already playing player does nothing.

- Pausing an already paused player does nothing.

- Pausing a stopped player does nothing.

- Stopping an already stopped player does nothing.

If we implement all this behavior directly inside the MusicPlayer class, we would need to check its current state every time one of its methods is called.

For example, the Play method would need to check whether the player is stopped, paused, or already playing, and execute different logic depending on the result.

As the number of states and operations grows, the amount of conditional logic can become difficult to maintain.

A way to solve this is by using the State pattern.

We create a common State interface and a concrete class for each possible state of the music player.

The MusicPlayer class maintains a reference to its current state. Whenever the user performs an operation, the MusicPlayer delegates it to the current state.

Each concrete state implements the behavior of the available operations and decides whether the player needs to transition to another state.

This way, we encapsulate the behavior associated with each state in its corresponding class, avoiding the need to centralize all the conditional logic in MusicPlayer.