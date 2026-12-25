package bridge.platformIndependent;

import platformSpecific.Platform;

public class Framework {
    protected Platform platform;

    Framework(Platform platform) {
        this.platform = platform;
    }

    public void Draw() {
        platform.ClearBuffer();
        platform.Render();
    }
}
