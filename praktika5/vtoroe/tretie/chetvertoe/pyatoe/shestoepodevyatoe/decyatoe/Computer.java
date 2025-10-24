package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe;

public class Computer {
    private Brand brand;
    private Processor processor;
    private Memory memory;
    private Monitor monitor;

    public Computer(Brand brand, Processor processor, Memory memory, Monitor monitor) {
        this.brand = brand;
        this.processor = processor;
        this.memory = memory;
        this.monitor = monitor;
    }

    @Override
    public String toString() {
        return "Компьютер: " + brand + "\n" + processor + "\n" + memory + "\n" + monitor;
    }
}

