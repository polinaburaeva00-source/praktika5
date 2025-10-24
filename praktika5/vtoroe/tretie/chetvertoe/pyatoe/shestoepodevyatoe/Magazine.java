package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe;

public class Magazine implements Printable {
    private String title;   // Название журнала
    private String issue;    // Номер выпуска

    public Magazine(String title, String issue) {
        this.title = title;
        this.issue = issue;
    }

    @Override
    public void print() {
        System.out.println("Журнал: " + title + ", Выпуск: " + issue);
    }
}

