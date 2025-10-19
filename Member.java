import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public abstract class Member {
    protected int id;
    protected String name;
    protected List<Book> borrowedBooks;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    // Common behaviors
    public void issueBook(Book book, LocalDate issueDate, LocalDate dueDate) {
        borrowedBooks.add(book);
        book.markIssued(this, issueDate, dueDate);
    }

    public void returnBook(Book book, LocalDate returnDate) {
        borrowedBooks.remove(book);
        LocalDate issueDate = null;
        long overdueDays = ChronoUnit.DAYS.between(issueDate == null ? returnDate : issueDate, returnDate);
        double fine = calculateFine(overdueDays);
        System.out.println("Book returned. Fine: ₹" + fine);
        book.markReturned();
    }

    // Abstract method for polymorphism
    public abstract double calculateFine(long overdueDays);

    public String getName() { return name; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
