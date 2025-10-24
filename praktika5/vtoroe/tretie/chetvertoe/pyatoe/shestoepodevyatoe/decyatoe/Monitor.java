package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe;

public class Monitor {
    private String model;
    private double size; // Размер в дюймах

    public Monitor(String model, double size) {
        this.model = model;
        this.size = size;
    }

    @Override
    public String toString() {
        return "Монитор: " + model + ", размер: " + size + " дюймов";
    }
}

