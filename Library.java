import java.time.LocalDate;
import java.util.*;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) { books.add(book); }
    public void addMember(Member member) { members.add(member); }

    public Book searchBook(int id) {
        for (Book book : books)
            if (book.getId() == id)
                return book;
        return null;
    }

    public Member searchMember(int id) {
        for (Member member : members)
            if (member.getId() == id)
                return member;
        return null;
    }

    public void issueBook(int memberId, int bookId) {
        Member member = searchMember(memberId);
        Book book = searchBook(bookId);

        if (book == null || member == null) {
            System.out.println("Invalid member or book ID!");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Book already issued!");
            return;
        }

        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(7);
        member.issueBook(book, issueDate, dueDate);
        System.out.println("Book issued successfully!");
    }

    public void returnBook(int memberId, int bookId) {
        Member member = searchMember(memberId);
        Book book = searchBook(bookId);

        if (book == null || member == null) {
            System.out.println("Invalid member or book ID!");
            return;
        }

        member.returnBook(book, LocalDate.now());
    }

    public void displayAllBooks() {
        for (Book book : books)
            System.out.println(book);
    }
}
