import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        // Sample Data
        library.addBook(new Book(101, "OOP in Java", "Balagurusamy"));
        library.addBook(new Book(102, "Data Structures", "Narasimha Karumanchi"));
        library.addMember(new Student(1, "Vinay"));
        library.addMember(new Faculty(2, "Dr. Sharma"));

        int choice;
        do {
            System.out.println("\n=== SMART LIBRARY MENU ===");
            System.out.println("1. Display Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> library.displayAllBooks();
                case 2 -> {
                    System.out.print("Enter Member ID: ");
                    int mid = sc.nextInt();
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();
                    library.issueBook(mid, bid);
                }
                case 3 -> {
                    System.out.print("Enter Member ID: ");
                    int mid = sc.nextInt();
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();
                    library.returnBook(mid, bid);
                }
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 4);
        sc.close();
    }
}

