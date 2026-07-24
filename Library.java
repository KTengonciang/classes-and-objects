import java.util.ArrayList;

/**
 * Library.java
 * Exercise: OOP Classes and Objects
 *
 * Owns the collection of books and knows how to manage itself - adding,
 * listing, and searching all live here instead of in Main, since this
 * is the object that's actually responsible for the book data.
 *
 * @author Tengo
 */
public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    // Lets other classes check if there's anything to search or display yet
    public boolean isEmpty() {
        return books.isEmpty();
    }

    // Prints every book currently in the library as an aligned table
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books added yet.");
            return;
        }

        System.out.println("Book List:");
        System.out.printf("%-22s %-16s %s%n", "Title", "Author", "Year");
        System.out.println("------------------------------------------------");
        for (Book book : books) {
            book.displayRow();
        }
    }

    // Searches for a book by exact, case-sensitive title match.
    // Returns the Book if found, or null if nothing matches.
    public Book searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }
}