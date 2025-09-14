package library;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {

    private Library library;
    private Book book1;

    @BeforeEach
    void setUp() {
        library = new Library();
        book1 = new Book("Effective Java", "Joshua Bloch", "12345");
        library.addBook(book1);
    }

    // Test 1: Check if a new book is available initially
    @Test
    void testIsAvailableInitially() {
        assertTrue(book1.isAvailable(), "A new book should be available initially");
    }

    // Test 2: Issue a book via Library
    @Test
    void testIssueBook() {
        boolean issued = library.issueBook("12345");
        assertTrue(issued, "Book should be issued successfully");
        assertFalse(book1.isAvailable(), "Book should not be available after issuing");
    }

    // Test 3: Return a book via Library
    @Test
    void testReturnBook() {
        library.issueBook("12345"); 
        boolean returned = library.returnBook("12345");
        assertTrue(returned, "Book should be returned successfully");
        assertTrue(book1.isAvailable(), "Book should be available again after returning");
    }

    // Test 4: Issue non-existent book
    @Test
    void testIssueNonExistentBook() {
        assertFalse(library.issueBook("99999"), "Issuing a non-existent book should fail");
    }

    // Test 5: Return non-existent book
    @Test
    void testReturnNonExistentBook() {
        assertFalse(library.returnBook("99999"), "Returning a non-existent book should fail");
    }
}
