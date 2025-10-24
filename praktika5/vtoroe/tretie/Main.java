package praktika5.vtoroe.tretie;

public class Main {
    public static void main(String[] args) {
        Nameable planet = new Planet("Земля");
        Nameable car = new Car("Тесла");
        Nameable animal = new Animal("Собака");

        System.out.println("Имя планеты: " + planet.getName());
        System.out.println("Имя машины: " + car.getName());
        System.out.println("Имя животного: " + animal.getName());
    }
}

