package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe;

public class Memory {
    private int size; // Размер в ГБ

    public Memory(int size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return "Оперативная память: " + size + " ГБ";
    }
}

