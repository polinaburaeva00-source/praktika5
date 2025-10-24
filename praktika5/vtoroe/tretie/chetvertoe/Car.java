package praktika5.vtoroe.tretie.chetvertoe;

public class Car implements Priceable {
    private String model;
    private double price; // Цена автомобиля

    public Car(String model, double price) {
        this.model = model;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public String getModel() {
        return model;
    }
}

