import java.time.Year;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Main.java
 * Exercise: OOP Classes and Objects
 *
 * Handles the menu and all user input. Doesn't touch the book list
 * directly - everything goes through the Library object instead.
 *
 * @author Tengo
 */
public class Main {

    // Author names: letters, digits, spaces, hyphens, apostrophes, periods
    // (for initials like "J.K. Rowling", or placeholder names like "Author 1"),
    // and need at least one real letter.
    private static final Pattern AUTHOR_PATTERN = Pattern.compile("^(?=.*[a-zA-Z])[a-zA-Z0-9\\s'.-]+$");

    private static final int MIN_YEAR = 1000;
    private static final int MAX_YEAR = Year.now().getValue();

    private static final String DIVIDER = "=======================================";

    private static Scanner sc = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {
        printTitleScreen();

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readValidInt("Choice: ", 1, 4);
            System.out.println();
            System.out.println(DIVIDER);
            System.out.println();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    displayBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
            }

            System.out.println();
            System.out.println(DIVIDER);
            System.out.println();
        }

        sc.close();
    }

    // ─── MENU ACTIONS ───────────────────────────────────────────────────────

    private static void addBook() {
        System.out.println("Add Book:");

        boolean addingMore = true;
        while (addingMore) {
            String title  = readNonEmptyText("Enter title: ");
            String author = readValidAuthor("Enter author: ");
            int    year   = readValidInt("Enter year: ", MIN_YEAR, MAX_YEAR);

            library.addBook(new Book(title, author, year));
            System.out.println();
            System.out.println("-> Book added successfully!");
            System.out.println(title + " by " + author + " (" + year + ")");
            System.out.println();

            addingMore = readYesNo("Add another book? (Y/N): ");
            if (addingMore) System.out.println();
        }
    }

    private static void displayBooks() {
        library.displayBooks();
    }

    private static void searchBook() {
        if (library.isEmpty()) {
            System.out.println("No books added yet.");
            return;
        }

        System.out.println("Search Book:");

        boolean searchingMore = true;
        while (searchingMore) {
            String title = readNonEmptyText("Enter a book to search: ");
            Book found = library.searchBook(title);
            System.out.println();

            if (found == null) {
                System.out.println("Book not found!");
            } else {
                System.out.println("Book found!");
                found.displayDetails();
            }
            System.out.println();

            searchingMore = readYesNo("Search another book? (Y/N): ");
            if (searchingMore) System.out.println();
        }
    }

    // ─── INPUT VALIDATION HELPERS ───────────────────────────────────────────

    // Reads text that can't be empty or just whitespace - used for titles,
    // since a book title can reasonably contain numbers or punctuation.
    private static String readNonEmptyText(String prompt) {
        String text;
        while (true) {
            System.out.print(prompt);
            text = sc.nextLine().trim();
            if (text.isEmpty()) {
                System.out.println();
                System.out.println("This can't be empty. Please try again.");
                System.out.println();
                continue;
            }
            break;
        }
        return text;
    }

    // Reads an author name - non-empty, at least one letter, and only
    // characters that actually make sense in a person's name.
    private static String readValidAuthor(String prompt) {
        String author;
        while (true) {
            System.out.print(prompt);
            author = sc.nextLine().trim();

            if (author.isEmpty()) {
                System.out.println();
                System.out.println("Author cannot be empty. Please try again.");
                System.out.println();
                continue;
            }
            if (!AUTHOR_PATTERN.matcher(author).matches()) {
                System.out.println();
                System.out.println("Invalid author. Letters, spaces, hyphens, apostrophes, and periods only.");
                System.out.println();
                continue;
            }
            break;
        }
        return author;
    }

    // Reads a whole number within [min, max], re-prompting on bad input.
    // Used for the menu choice and the publication year.
    private static int readValidInt(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(sc.nextLine().trim());
                if (value < min || value > max) {
                    System.out.println();
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                    System.out.println();
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println();
                System.out.println("Invalid input. Please enter a whole number.");
                System.out.println();
            }
        }
        return value;
    }

    // Reads a Y/N answer - takes y, yes, n, or no, in any case, and keeps
    // asking again if the user types anything else.
    private static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim().toLowerCase();

            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no"))  return false;

            System.out.println();
            System.out.println("Please enter Y or N.");
            System.out.println();
        }
    }

    // ─── DISPLAY ─────────────────────────────────────────────────────────────

    private static void printTitleScreen() {
        System.out.println();
        System.out.println(DIVIDER);
        System.out.println(centerText("LIBRARY SYSTEM", DIVIDER.length()));
        System.out.println(DIVIDER);
        System.out.println(centerText("Manage your book collection.", DIVIDER.length()));
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("Menu");
        System.out.println("1 - Add Book");
        System.out.println("2 - Display Book");
        System.out.println("3 - Search Book");
        System.out.println("4 - Exit");
        System.out.println();
    }

    // Centers a line of text by padding its left side with spaces, based on
    // how wide the divider is.
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        if (padding <= 0) return text;
        return " ".repeat(padding) + text;
    }
}