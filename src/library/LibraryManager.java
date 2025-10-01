package library;
import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
public class LibraryManager implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Book> books = new ArrayList<>();
    private List<Borrower> borrowers = new ArrayList<>();
    private List<LoanRecord> loans = new ArrayList<>();

    public boolean addBook(Book b) {
        if (findBookByISBN(b.getIsbn()) != null) return false;
        books.add(b);
        return true;
    }

    public boolean removeBook(String isbn) {
        Book b = findBookByISBN(isbn);
        if (b == null) return false;
        for (LoanRecord lr : loans) {
            if (lr.getIsbn().equals(isbn) && !lr.isReturned()) return false;
        }
        books.remove(b);
        return true;
    }

    public Book findBookByISBN(String isbn) {
        for (Book b : books) if (b.getIsbn().equalsIgnoreCase(isbn.trim())) return b;
        return null;
    }

    public List<Book> findBooksByTitleOrAuthor(String keyword) {
        String k = keyword.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(k) || b.getAuthor().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public List<Book> getBooks() { return books; }

    public void addOrUpdateBorrower(Borrower br) {
        Borrower found = findBorrowerById(br.getId());
        if (found == null) borrowers.add(br);
        else {
            borrowers.remove(found);
            borrowers.add(br);
        }
    }

    public Borrower findBorrowerById(String id) {
        for (Borrower b : borrowers) if (b.getId().equalsIgnoreCase(id.trim())) return b;
        return null;
    }

    public List<Borrower> getBorrowers() { return borrowers; }

    public boolean borrowBook(String isbn, Borrower br, int loanDays) {
        Book book = findBookByISBN(isbn);
        if (book == null || !book.isAvailable()) return false;
        addOrUpdateBorrower(br);
        LoanRecord lr = new LoanRecord(isbn, br.getId(), LocalDate.now(), loanDays);
        loans.add(lr);
        book.setAvailable(false);
        return true;
    }

    public boolean returnBook(String isbn) {
    return returnBook(isbn, 0.0);  
}

    public boolean returnBook(String isbn, double fine) {
    for (LoanRecord lr : loans) {
        if (lr.getIsbn().equalsIgnoreCase(isbn) && !lr.isReturned()) {
            lr.setReturnDate(LocalDate.now());
            lr.setFine(fine); 
            Book b = findBookByISBN(isbn);
            if (b != null) {
                b.setAvailable(true);
            }
            return true;
        }
    }
    return false;
}
    public LoanRecord findActiveLoanByIsbn(String isbn) {
        for (LoanRecord lr : loans) {
            if (lr.getIsbn().equalsIgnoreCase(isbn) && !lr.isReturned()) return lr;
        }
        return null;
    }

    public List<LoanRecord> getLoans() { return loans; }

    public void sortBooks(String criteria, boolean asc) {
        Comparator<Book> comp;
        switch (criteria.toLowerCase()) {
            case "title": comp = Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER); break;
            case "author": comp = Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER); break;
            case "year": comp = Comparator.comparingInt(Book::getYear); break;
            case "availability":
                comp = Comparator.comparing(Book::isAvailable).reversed(); // available first
                break;
            default: comp = Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER);
        }
        if (!asc) comp = comp.reversed();
        books.sort(comp);
    }

    public void saveToFile(File f) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))) {
            oos.writeObject(this);
        }
    }

    public static LibraryManager loadFromFile(File f) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (LibraryManager) ois.readObject();
        }
    }

    public void exportBooksToCSV(File f) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(f))) {
            pw.println("ISBN,Title,Author,Year,Genre,Available");
            for (Book b : books) {
                String line = String.format("\"%s\",\"%s\",\"%s\",%d,\"%s\",%s",
                        b.getIsbn(), b.getTitle().replace("\"","\"\""),
                        b.getAuthor().replace("\"","\"\""), b.getYear(),
                        b.getGenre().replace("\"","\"\""), b.isAvailable() ? "Yes" : "No");
                pw.println(line);
            }
        }
    }

}
