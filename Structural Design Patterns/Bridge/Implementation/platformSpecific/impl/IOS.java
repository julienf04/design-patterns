package platformSpecific.impl;

import platformSpecific.Platform;

public class IOS implements Platform {
    @Override
    public void ClearBuffer() {
        System.out.println("Clear Buffer IOS Implementation");
    }

    @Override
    public void Render() {
        System.out.println("Render IOS Implementation");
    }
}
