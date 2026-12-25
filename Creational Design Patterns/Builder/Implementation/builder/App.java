package builder;

public class App {
    public static void main(String[] args) {
        ComputerBuilder builder = new ComputerBuilder();
        builder.BuildResolution(new Resolution(1920, 1080));
        Computer computer = builder.GetResult();

        computer.TurnOn();
        computer.Use();
        computer.TurnOff();
    }
}
