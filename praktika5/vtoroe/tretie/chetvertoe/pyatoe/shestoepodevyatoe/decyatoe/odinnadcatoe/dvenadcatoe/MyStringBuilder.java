package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe.odinnadcatoe.dvenadcatoe;

import java.util.ArrayList;
import java.util.List;

public class MyStringBuilder {
    private StringBuilder stringBuilder;
    private List<Command> commands; // Список операций для undo

    public MyStringBuilder() {
        this.stringBuilder = new StringBuilder();
        this.commands = new ArrayList<>();
    }

    public void append(String str) {
        Command command = new AppendCommand(this, str);
        command.execute();
        commands.add(command); // Сохраняем команду
    }

    public void delete(int start, int end) {
        stringBuilder.delete(start, end);
    }

    public int length() {
        return stringBuilder.length();
    }

    public String toString() {
        return stringBuilder.toString();
    }

    public void undo() {
        if (!commands.isEmpty()) {
            Command command = commands.remove(commands.size() - 1); // Удаляем последнюю команду
            command.undo(); // Выполняем откат
        }
    }
}
