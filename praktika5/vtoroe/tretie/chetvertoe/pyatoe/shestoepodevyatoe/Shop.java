package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe;

public class Shop implements Printable {
    private String name;     // Название магазина
    private String address;  // Адрес магазина

    public Shop(String name, String address) {
        this.name = name;
        this.address = address;
    }

    @Override
    public void print() {
        System.out.println("Магазин: " + name + ", Адрес: " + address);
    }
}

