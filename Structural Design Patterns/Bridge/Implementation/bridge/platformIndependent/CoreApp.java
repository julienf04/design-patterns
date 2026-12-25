package bridge.platformIndependent;

import platformSpecific.Platform;
import platformSpecific.impl.Android;

public class CoreApp {
    public static void main(String[] args) {

        // if (We're in Android) then
        Platform platform = new Android();
        // else if (We're in iOS) then
        // Platform platform = new IOS();
        // else if ...

        Framework framework = new Framework(platform);

        // When we need it:
        framework.Draw();
    }
}
