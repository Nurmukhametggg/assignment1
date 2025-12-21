import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/* =========================
   Task 1 – Class Rectangle
   ========================= */


/* =====================
   Task 2 – Class Book
   ===================== */

/* ==========================
   Task 3 – LibraryApp
   ========================== */
public class LibraryApp {

    private List<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("\nWelcome to Library App!");
            System.out.println("1. Print all books");
            System.out.println("2. Add new book");
            System.out.println("3. Search books by title");
            System.out.println("4. Borrow a book");
            System.out.println("5. Return a book");
            System.out.println("6. Delete a book by id");
            System.out.println("7. Quit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> printAllBooks();
                case 2 -> addBook();
                case 3 -> searchByTitle();
                case 4 -> borrowBook();
                case 5 -> returnBook();
                case 6 -> deleteBook();
                case 7 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void printAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library");
            return;
        }
        books.forEach(System.out::println);
    }

    private void addBook() {
        try {
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Author: ");
            String author = scanner.nextLine();
            System.out.print("Year: ");
            int year = scanner.nextInt();
            scanner.nextLine();

            books.add(new Book(title, author, year));
            System.out.println("Book added");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void searchByTitle() {
        System.out.print("Enter part of title: ");
        String part = scanner.nextLine().toLowerCase();

        books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(part))
                .forEach(System.out::println);
    }

    private void borrowBook() {
        System.out.print("Enter book id: ");
        int id = scanner.nextInt();

        for (Book b : books) {
            if (b.getId() == id) {
                if (b.isAvailable()) {
                    b.markAsBorrowed();
                    System.out.println("Book borrowed");
                } else {
                    System.out.println("Book already borrowed");
                }
                return;
            }
        }
        System.out.println("Book not found");
    }

    private void returnBook() {
        System.out.print("Enter book id: ");
        int id = scanner.nextInt();

        for (Book b : books) {
            if (b.getId() == id) {
                if (!b.isAvailable()) {
                    b.markAsReturned();
                    System.out.println("Book returned");
                }
                return;
            }
        }
        System.out.println("Book not found");
    }

    private void deleteBook() {
        System.out.print("Enter book id: ");
        int id = scanner.nextInt();

        books.removeIf(b -> b.getId() == id);
        System.out.println("If book existed, it was removed");
    }

    public static void main(String[] args) {
        new LibraryApp().run();
    }
}















