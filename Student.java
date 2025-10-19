public class Student extends Member {
    private static final int MAX_BOOKS = 3;
    private static final double FINE_PER_DAY = 2.0;

    public Student(int id, String name) {
        super(id, name);
    }

    @Override
    public double calculateFine(long overdueDays) {
        return overdueDays > 0 ? overdueDays * FINE_PER_DAY : 0;
    }

    public boolean canIssueMoreBooks() {
        return borrowedBooks.size() < MAX_BOOKS;
    }
}