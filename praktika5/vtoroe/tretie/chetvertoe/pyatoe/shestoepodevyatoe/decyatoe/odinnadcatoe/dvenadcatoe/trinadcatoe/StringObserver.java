package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe.odinnadcatoe.dvenadcatoe.trinadcatoe;

public class StringObserver implements Observer {
    private String name;

    public StringObserver(String name) {
        this.name = name;
    }

    @Override
    public void update() {
        System.out.println(name + " уведомлен об изменении строки.");
    }
}

