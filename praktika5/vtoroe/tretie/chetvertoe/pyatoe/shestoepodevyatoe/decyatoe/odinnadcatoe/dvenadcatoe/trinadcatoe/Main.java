package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe.odinnadcatoe.dvenadcatoe.trinadcatoe;

public class Main {
    public static void main(String[] args) {
        ObservableStringBuilder observableStringBuilder = new ObservableStringBuilder();

        StringObserver observer1 = new StringObserver("Наблюдатель 1");
        StringObserver observer2 = new StringObserver("Наблюдатель 2");

        observableStringBuilder.addObserver(observer1);
        observableStringBuilder.addObserver(observer2);

        observableStringBuilder.append("Привет");
        observableStringBuilder.append(" Мир");
        observableStringBuilder.delete(0, 6);

        System.out.println("Текущий текст: " + observableStringBuilder.toString());
    }
}

