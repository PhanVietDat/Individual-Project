package library;
import java.io.Serializable;
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    private String isbn;
    private String title;
    private String author;
    private int year;
    private String genre;
    private boolean available = true;

    public Book(String isbn, String title, String author, int year, String genre) {
        this.isbn = isbn.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.year = year;
        this.genre = genre.trim();
        this.available = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    

    @Override
    public String toString() {
        return isbn + " - " + title + " by " + author;
    }
}


