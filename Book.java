import java.time.LocalDate;

public class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;
    private Member issuedTo;
    private LocalDate issueDate;
    private LocalDate dueDate;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    // Getters and Setters (Encapsulation)
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }
    public Member getIssuedTo() { return issuedTo; }

    // Book Issue and Return
    public void markIssued(Member member, LocalDate issueDate, LocalDate dueDate) {
        this.isIssued = true;
        this.issuedTo = member;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public void markReturned() {
        this.isIssued = false;
        this.issuedTo = null;
        this.issueDate = null;
        this.dueDate = null;
    }

    @Override
    public String toString() {
        return id + " - " + title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
    }
}
