package praktika5.vtoroe.tretie.chetvertoe;

public class Product implements Priceable {
    private String name;
    private double price; // Цена продукта

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}

