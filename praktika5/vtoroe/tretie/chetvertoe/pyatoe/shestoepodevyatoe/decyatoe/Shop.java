package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe;

import java.util.ArrayList;
import java.util.List;

public class Shop {
    private List<Computer> computers;

    public Shop() {
        computers = new ArrayList<>();
    }

    public void addComputer(Computer computer) {
        computers.add(computer);
    }

    public void removeComputer(Computer computer) {
        computers.remove(computer);
    }

    public Computer searchComputer(Brand brand) {
        for (Computer computer : computers) {
            if (computer.toString().contains(brand.toString())) {
                return computer;
            }
        }
        return null; // Если не найден
    }

    public void displayComputers() {
        for (Computer computer : computers) {
            System.out.println(computer);
        }
    }
}
