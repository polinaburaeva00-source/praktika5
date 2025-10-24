package praktika5.vtoroe.tretie.chetvertoe;

public class Main {
    public static void main(String[] args) {
        Priceable product = new Product("Laptop", 1200.99);
        Priceable book = new Book("Java Programming", 29.99);
        Priceable car = new Car("Tesla Model S", 79999.99);

        System.out.println("Цена продукта (" + ((Product) product).getName() + "): " + product.getPrice() + " USD");
        System.out.println("Цена книги (" + ((Book) book).getTitle() + "): " + book.getPrice() + " USD");
        System.out.println("Цена автомобиля (" + ((Car) car).getModel() + "): " + car.getPrice() + " USD");
    }
}

