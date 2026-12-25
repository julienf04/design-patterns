package platformSpecific.impl;

import platformSpecific.Platform;

public class Windows implements Platform {
    @Override
    public void ClearBuffer() {
        System.out.println("Clear Buffer Windows Implementation");
    }

    @Override
    public void Render() {
        System.out.println("Render Windows Implementation");
    }
}
