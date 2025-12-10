import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryMain {

    private static Book findBookById(List<Book> catalogue, int id) {
        for (Book book : catalogue) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Book> bookCatalogue = new ArrayList<>();

        bookCatalogue.add(new Book(1, "Dune", "Frank Herbert", true));
        bookCatalogue.add(new Book(2, "1984", "George Orwell", true));
        bookCatalogue.add(new Book(3, "The Hobbit", "J.R.R. Tolkien", false));
        bookCatalogue.add(new Book(4, "Brave New World", "Aldous Huxley", true));
        bookCatalogue.add(new Book(5, "The Prince", "Niccollo Machiavelli", true));
        
        System.out.println("===== Library Simulation Started =====");

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Search Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Select an option (1-4): ");
            
            String choice = scanner.nextLine();
            
            try {
                switch (choice) {
                    case "1": // Search
                        System.out.print("Enter search query (title or author): ");
                        String query = scanner.nextLine().toLowerCase();
                        System.out.println("\nID | Title | Author | Status");
                        for (Book book : bookCatalogue) {
                            if (book.getTitle().toLowerCase().contains(query) || book.getAuthor().toLowerCase().contains(query)) {
                                System.out.println(book);
                            }
                        }
                        break;
                    case "2":
                        System.out.println("\nAvailable Books:");
                        System.out.println("ID | Title | Author | Status");
                        for (Book book : bookCatalogue) {
                            if (book.isAvailable()) {
                                System.out.println(book);
                            }
                        }
                        System.out.print("Enter the ID of the book to borrow: ");
                        int borrowId = Integer.parseInt(scanner.nextLine());
                        Book borrowBook = findBookById(bookCatalogue, borrowId);
                        
                        if (borrowBook != null && borrowBook.isAvailable()) {
                            borrowBook.setAvailable(false);
                            System.out.println("Successfully borrowed: " + borrowBook.getTitle());
                        } else if (borrowBook != null) {
                            System.out.println("'" + borrowBook.getTitle() + "' is already borrowed.");
                        } else {
                            System.out.println("Invalid book ID.");
                        }
                        break;
                    case "3":
                        System.out.println("\nBorrowed Books:");
                        System.out.println("ID | Title | Author | Status");
                        for (Book book : bookCatalogue) {
                            if (!book.isAvailable()) {
                                System.out.println(book);
                            }
                        }
                        System.out.print("Enter the ID of the book to return: ");
                        int returnId = Integer.parseInt(scanner.nextLine());
                        Book returnBook = findBookById(bookCatalogue, returnId);

                        if (returnBook != null && !returnBook.isAvailable()) {
                            returnBook.setAvailable(true);
                            System.out.println("Successfully returned: " + returnBook.getTitle());
                        } else if (returnBook != null) {
                            System.out.println("'" + returnBook.getTitle() + "' was not borrowed.");
                        } else {
                            System.out.println("Invalid book ID.");
                        }
                        break;
                    case "4": // Exit
                        long borrowedCount = bookCatalogue.stream().filter(b -> !b.isAvailable()).count();
                        System.out.println("\nLibrary Session Ended. Total books currently borrowed: " + borrowedCount);
                        return;
                    default:
                        System.out.println("Invalid option. Please choose 1, 2, 3, or 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number for the ID.");
            }
        }
    }
}