package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe.odinnadcatoe.dvenadcatoe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MyStringBuilder myStringBuilder = new MyStringBuilder();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введите строку для добавления (или 'undo' для отмены, 'exit' для выхода): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            } else if (input.equalsIgnoreCase("undo")) {
                myStringBuilder.undo();
            } else {
                myStringBuilder.append(input);
            }

            System.out.println("Текущий текст: " + myStringBuilder);
        }

        scanner.close();
    }
}

