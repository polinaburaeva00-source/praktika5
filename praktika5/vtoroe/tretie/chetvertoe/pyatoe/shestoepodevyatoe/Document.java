package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe;

public class Document implements Printable {
    private String content;

    public Document(String content) {
        this.content = content;
    }

    @Override
    public void print() {
        System.out.println("Печать документа: " + content);
    }
}

