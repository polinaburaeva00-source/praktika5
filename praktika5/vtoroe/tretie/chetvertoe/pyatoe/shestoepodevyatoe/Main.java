package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe;

public class Main {
    public static void main(String[] args) {
        // Создаем массив типа Printable
        Printable[] printables = new Printable[5];

        // Заполняем массив книгами и журналами
        printables[0] = new Book("1984", "Джордж Оруэлл");
        printables[1] = new Book("Мастера и Маргарита", "Булгаков");
        printables[2] = new Magazine("National Geographic", "Январь 2023");
        printables[3] = new Magazine("Наука и Жизнь", "Июль 2023");
        printables[4] = new Shop("Книжный мир", "Улица Ленина, 123"); // Пример магазина

        // Проходим по массиву и вызываем метод print() для каждого объекта
        for (Printable printable : printables) {
            printable.print();
        }
    }
}
