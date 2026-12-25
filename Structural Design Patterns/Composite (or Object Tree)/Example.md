### Example description:

Imagine you're creating a system for the whole world. This is
an alert system. In this system, you need to alert certain people
about something. You'll alert those people through their devices
The supported devices are:
- Mobile
- PC
- Smartwatch

The standard division of the world is:

- The world is divided into continents.
- The continents are divided into countries.
- The countries are divided into states or provinces.
- The states or provinces are divided into districts.

* The system needs to be able to have different non-standard 
ways to separate the world, not only those mentioned above.

You need to be able to alert people on the whole world, or just
some continents, or just some countries, or just some
states/provinces, or just some districts, or just some
non-standard separation.

This problem creates a hierarchy, so maybe the Composite Pattern
can help.