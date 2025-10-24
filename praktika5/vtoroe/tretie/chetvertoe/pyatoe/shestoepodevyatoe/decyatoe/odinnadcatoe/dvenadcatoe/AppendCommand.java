package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe.odinnadcatoe.dvenadcatoe;

public class AppendCommand implements Command {
    private MyStringBuilder myStringBuilder;
    private String text;

    public AppendCommand(MyStringBuilder myStringBuilder, String text) {
        this.myStringBuilder = myStringBuilder;
        this.text = text;
    }

    @Override
    public void execute() {
        myStringBuilder.append(text);
    }

    @Override
    public void undo() {
        myStringBuilder.delete(myStringBuilder.length() - text.length(), myStringBuilder.length());
    }
}

