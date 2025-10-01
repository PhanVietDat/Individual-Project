package library;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class LoanRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    private String isbn;
    private String borrowerId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fine = 0.0;

    public LoanRecord(String isbn, String borrowerId, LocalDate borrowDate, int loanDays) {
        this.isbn = isbn;
        this.borrowerId = borrowerId;
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(loanDays);
        this.returnDate = null;
        this.fine = 0.0;
    }

    public String getIsbn() { 
        return isbn;
    }
    public String getBorrowerId() { 
        return borrowerId;
    }
    public LocalDate getBorrowDate() { 
        return borrowDate; 
    }
    public LocalDate getDueDate() { 
        return dueDate; 
    }
    public LocalDate getReturnDate() { 
        return returnDate; 
    }
    public void setReturnDate(LocalDate returnDate) { 
        this.returnDate = returnDate; 
    }

    public double getFine() { 
        return fine;
    }
    public void setFine(double fine) { 
        this.fine = fine; 
    }

    public boolean isReturned() { 
        return returnDate != null; 
    }

    public long getLoanDurationDays() {
        LocalDate endDate = (returnDate != null) ? returnDate : LocalDate.now();
        return ChronoUnit.DAYS.between(borrowDate, endDate);
    }

    public long getDaysLate() {
        LocalDate compare = (returnDate == null) ? LocalDate.now() : returnDate;
        if (compare.isAfter(dueDate)) {
            return ChronoUnit.DAYS.between(dueDate, compare);
        }
        return 0L;
    }

    @Override
    public String toString() {
        return isbn + " - " + borrowerId + " (" + borrowDate + " -> " +
               (returnDate != null ? returnDate : "ongoing") + ") fine=" + fine;
    }
}



