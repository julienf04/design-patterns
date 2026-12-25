### Example description:

You're creating an app that is available on several platforms.
The app is available on Android, iOS, Windows, MacOS, and Linux.
The app consists of a ball that is able to bounce off the
edges of the screen and fall with gravity.
It's like a game.

It would be very costly and exhausting to repeat the code on
each platform, and we want to decouple the platforms from
each other.

So, a good way to solve this is by using the Bridge Design Pattern,
where we can make a core app where we can program the physics,
ball behaviour, and all we need. And we "Bridge" the core app
and the platform-specific code with the Bridge Pattern.
