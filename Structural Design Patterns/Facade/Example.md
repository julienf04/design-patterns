### Example description:
;
You're creating an app. For now, it doesn't matter what the app does.
The important thing is that you need to use decided to use
a 3rd-party library. It is a very complex and reliable library
that performs physical calculations.
But you only need some features for your app and you think it's
better to uncouple the library from your domain.
So you think it's a good idea to use the Facade Design Pattern
to make a simple interface that meets your needs
from a complex library.

The only feature you need is:
- Calculate the final position of a 2D object following a
parabolic trajectory. The result will be calculated based on
the initial position (2D vector); the initial velocity (2D vector);
and where the floor is (the height, a decimal value).

The feature will always use the Earth's gravity.