package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe;

public class Processor {
    private String model;
    private double speed; // Частота в ГГц

    public Processor(String model, double speed) {
        this.model = model;
        this.speed = speed;
    }

    @Override
    public String toString() {
        return "Процессор: " + model + ", скорость: " + speed + " ГГц";
    }
}

