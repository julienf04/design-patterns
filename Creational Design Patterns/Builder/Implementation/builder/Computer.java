package builder;

public class Computer {
    ///////////////////////////////
    // Attributes
    ///////////////////////////////

    Integer RAM;
    Resolution resolution;
    Processor processor;
    Integer storage;



    ///////////////////////////////
    // Constructors
    ///////////////////////////////

    Computer() {
        RAM = 8;
        processor = new Processor();
        storage = 256;
    }


    ///////////////////////////////
    // Methods
    ///////////////////////////////

    void TurnOn() {
        System.out.println("Turning on the computer");
    }

    void TurnOff() {
        System.out.println("Turning off the computer");
    }

    void Use() {
        System.out.println("Using the computer");
    }



    ///////////////////////////////
    // Getters & Setters
    ///////////////////////////////

    void SetRAM(Integer ram) {
        this.RAM = ram;
    }

    void SetResolution(Resolution resolution) {
        this.resolution = resolution;
    }

    void SetProcessor(Processor processor) {
        this.processor = processor;
    }

    void SetStorage(Integer storage) {
        this.storage = storage;
    }

}