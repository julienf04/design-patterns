package builder;

public class ComputerBuilder {
    Computer computer;

    ComputerBuilder() {
        Reset();
    }

    void Reset() {
        computer = new Computer();
    }

    void BuildRAM(Integer ram) {
        computer.SetRAM(ram);
    }

    void BuildResolution(Resolution resolution) {
        computer.SetResolution(resolution);
    }

    void BuildProcessor(Processor processor) {
        computer.SetProcessor(processor);
    }

    void BuildStorage(Integer storage) {
        computer.SetStorage(storage);
    }

    Computer GetResult() {
        return computer;
    }
}
