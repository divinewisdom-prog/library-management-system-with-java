import java.util.ArrayList;

class Book {
    private String title;
    private String author;
    private String isbn;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Getter for ISBN
    public String getIsbn() {
        return isbn;
    }

    // Display book details
    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println();
    }
}

public class Main {
    private static ArrayList<Book> collection = new ArrayList<>();

    // Add a book
    public static void addBook(Book book) {
        collection.add(book);
        System.out.println("Book added successfully.");
    }

    // Remove a book by ISBN
    public static void removeBook(String isbn) {
        for (Book book : collection) {
            if (book.getIsbn().equals(isbn)) {
                collection.remove(book);
                System.out.println("Book removed successfully.");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // Display all books
    public static void displayCollection() {
        System.out.println("\nBook Collection:");
        for (Book book : collection) {
            book.displayBook();
        }
    }

    public static void main(String[] args) {
        Book book1 = new Book("Things Fall Apart", "Chinua Achebe", "12345");
        Book book2 = new Book("Brothers kazmarov", "fyodor doestrovesky", "67890");

        addBook(book1);
        addBook(book2);

        displayCollection();

        removeBook("12345");

        displayCollection();
    }
}