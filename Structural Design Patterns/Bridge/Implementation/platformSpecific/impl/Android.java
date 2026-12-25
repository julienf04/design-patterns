package platformSpecific.impl;

import platformSpecific.Platform;

public class Android implements Platform {
    @Override
    public void ClearBuffer() {
        System.out.println("Clear Buffer Android Implementation");
    }

    @Override
    public void Render() {
        System.out.println("Render Android Implementation");
    }
}
