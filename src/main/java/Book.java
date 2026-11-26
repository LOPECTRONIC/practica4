import java.time.Year;
public class Book {
    String title, author;
    int year;
    public Book() {}
    public Book(String title, String author, int year) {
        this.title = title; this.author = author; this.year = year;
    }
    public void showInformation() {
        System.out.println("Title: " + title + "\nAuthor: " + author + "\nYear: " + year);
    }
    public boolean isOldBook() { return Year.now().getValue() - year > 20; }
}
