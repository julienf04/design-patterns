package platformSpecific.impl;

import platformSpecific.Platform;

public class MacOS implements Platform {
    @Override
    public void ClearBuffer() {
        System.out.println("Clear Buffer MacOS Implementation");
    }

    @Override
    public void Render() {
        System.out.println("Render MacOS Implementation");
    }
}
