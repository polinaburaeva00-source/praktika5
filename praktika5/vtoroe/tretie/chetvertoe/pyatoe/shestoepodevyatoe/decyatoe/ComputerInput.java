package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe;

import java.util.Scanner;

public class ComputerInput implements InputInterface {
    private Scanner scanner = new Scanner(System.in);

    @Override
    public Computer inputComputer() {
        System.out.print("Введите марку компьютера (DELL, HP, LENOVO, ASUS, ACER): ");
        Brand brand = Brand.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Введите модель процессора: ");
        String processorModel = scanner.nextLine();

        System.out.print("Введите скорость процессора (ГГц): ");
        double processorSpeed = Double.parseDouble(scanner.nextLine());

        System.out.print("Введите объем оперативной памяти (ГБ): ");
        int memorySize = Integer.parseInt(scanner.nextLine());

        System.out.print("Введите модель монитора: ");
        String monitorModel = scanner.nextLine();

        System.out.print("Введите размер монитора (дюймы): ");
        double monitorSize = Double.parseDouble(scanner.nextLine());

        return new Computer(brand,
                new Processor(processorModel, processorSpeed),
                new Memory(memorySize),
                new Monitor(monitorModel, monitorSize));
    }
}
