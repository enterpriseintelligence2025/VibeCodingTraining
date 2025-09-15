package JavaCode;

import java.util.ArrayList;
public class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.title);
    }

    void showAllBooks() {
        System.out.println("\nAll Books in Library:");
        for (Book book : books) {
            book.displayInfo();
        }
    }

    void borrowBook(String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title) && book.isAvailable) {
                book.isAvailable = false;
                System.out.println("You borrowed: " + book.title);
                return;
            }
        }
        System.out.println("Book not available.");
    }

    void returnBook(String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title) && !book.isAvailable) {
                book.isAvailable = true;
                System.out.println("You returned: " + book.title);
                return;
            }
        }
        System.out.println("Book not recognized or already returned.");
    }
}