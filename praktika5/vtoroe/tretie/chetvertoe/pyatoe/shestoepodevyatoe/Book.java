package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe;

public class Book implements Printable {
    private String title;  // Название книги
    private String author; // Автор книги

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public void print() {
        System.out.println("Книга: " + title + ", Автор: " + author);
    }
}

