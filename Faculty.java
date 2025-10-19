public class Faculty extends Member {
    private static final int MAX_BOOKS = 5;
    private static final double FINE_PER_DAY = 1.0;

    public Faculty(int id, String name) {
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

