package library;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Interface to say that something can be issued and returned
interface Issueable {
    boolean issue();
    boolean returnBack();
}

// A general library item 
class LibraryItem {
    protected String title;
    protected String author;
    protected String isbn;

    public LibraryItem(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
}

// Book inherits from LibraryItem and also implements Issueable
class Book extends LibraryItem implements Issueable {
    private boolean available;

    public Book(String title, String author, String isbn) {
        super(title, author, isbn);
        this.available = true; // when we add a new book, it is available by default
    }

    // Try to issue the book 
    @Override
    public boolean issue() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    // Try to return the book 
    @Override
    public boolean returnBack() {
        if (!available) {
            available = true;
            return true;
        }
        return false;
    }

    // To check availability
    public boolean isAvailable() {
        return available;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (ISBN: " + isbn + ") - " +
               (available ? "Available" : "Issued");
    }
}

// Library will store and manage all the books
class Library {
    private Map<String, Book> books = new HashMap<>();

    // Add a new book 
    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    // Issue a book if found
    public boolean issueBook(String isbn) {
        Book book = books.get(isbn);
        if (book != null) {
            return book.issue();
        }
        return false;
    }

    // Return a book if it exists
    public boolean returnBook(String isbn) {
        Book book = books.get(isbn);
        if (book != null) {
            return book.returnBack();
        }
        return false;
    }

    // Check if a particular book is available
    public boolean isBookAvailable(String isbn) {
        Book book = books.get(isbn);
        return book != null && book.isAvailable();
    }

    // Show all the books in library
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        for (Book b : books.values()) {
            System.out.println(b);
        }
    }
}

// Main menu class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Check Availability");
            System.out.println("5. Show All Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();
                    library.addBook(new Book(title, author, isbn));
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter ISBN to issue: ");
                    String issueIsbn = sc.nextLine();
                    if (library.issueBook(issueIsbn)) {
                        System.out.println("Book issued successfully.");
                    } else {
                        System.out.println("Book not available or does not exist.");
                    }
                    break;

                case 3:
                    System.out.print("Enter ISBN to return: ");
                    String returnIsbn = sc.nextLine();
                    if (library.returnBook(returnIsbn)) {
                        System.out.println("Book returned successfully.");
                    } else {
                        System.out.println("Invalid ISBN or book was not issued.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ISBN to check availability: ");
                    String checkIsbn = sc.nextLine();
                    if (library.isBookAvailable(checkIsbn)) {
                        System.out.println("Book is available.");
                    } else {
                        System.out.println("Book is not available.");
                    }
                    break;

                case 5:
                    library.displayBooks();
                    break;

                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

