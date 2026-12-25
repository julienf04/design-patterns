package platformSpecific.impl;

import platformSpecific.Platform;

public class Linux implements Platform {
    @Override
    public void ClearBuffer() {
        System.out.println("Clear Buffer Linux Implementation");
    }

    @Override
    public void Render() {
        System.out.println("Render Linux Implementation");
    }
}
