package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Shop shop = new Shop();
        ComputerInput computerInput = new ComputerInput();
        Scanner scanner = new Scanner(System.in);

        String action;

        do {
            System.out.println("Выберите действие: 1-Добавить компьютер, 2-Удалить компьютер, 3-Поиск компьютера, 4-Показать все компьютеры, 5-Выход");
            action = scanner.nextLine();

            switch (action) {
                case "1":
                    Computer computer = computerInput.inputComputer();
                    shop.addComputer(computer);
                    System.out.println("Компьютер добавлен.");
                    break;
                case "2":
                    System.out.print("Введите марку компьютера для удаления (DELL, HP, LENOVO, ASUS, ACER): ");
                    Brand brandToRemove = Brand.valueOf(scanner.nextLine().toUpperCase());
                    Computer foundComputer = shop.searchComputer(brandToRemove);
                    if (foundComputer != null) {
                        shop.removeComputer(foundComputer);
                        System.out.println("Компьютер удалён.");
                    } else {
                        System.out.println("Компьютер не найден.");
                    }
                    break;
                case "3":
                    System.out.print("Введите марку компьютера для поиска (DELL, HP, LENOVO, ASUS, ACER): ");
                    Brand brandToSearch = Brand.valueOf(scanner.nextLine().toUpperCase());
                    Computer searchedComputer = shop.searchComputer(brandToSearch);
                    if (searchedComputer != null) {
                        System.out.println("Найденный компьютер:\n" + searchedComputer);
                    } else {
                        System.out.println("Компьютер не найден.");
                    }
                    break;
                case "4":
                    System.out.println("Все доступные компьютеры:");
                    shop.displayComputers();
                    break;
                case "5":
                    System.out.println("Выход.");
                    break;
                default:
                    System.out.println("Некорректный ввод. Попробуйте снова.");
            }
        } while (!action.equals("5"));

        scanner.close();
    }
}

