package builder;

public class Resolution {
    Integer width;
    Integer height;

    Resolution(Integer width, Integer height) {
        this.width = width;
        this.height = height;
    }

    Integer GetWidth() {
        return width;
    }

    Integer GetHeight() {
        return height;
    }

    void SetWidth(Integer width) {
        this.width = width;
    }

    void SetHeight(Integer height) {
        this.height = height;
    }
}
