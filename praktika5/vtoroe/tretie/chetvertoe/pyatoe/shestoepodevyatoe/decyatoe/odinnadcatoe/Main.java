package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe.odinnadcatoe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите температуру в Цельсиях: ");
        double celsius = scanner.nextDouble();

        TemperatureConverter converter = new TemperatureConverter(celsius);

        // Выводим результаты конвертации
        System.out.println(converter);

        scanner.close();
    }
}

