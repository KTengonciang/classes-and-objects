/**
 * Book.java
 * Exercise: OOP Classes and Objects
 *
 * Represents one book in the library - just holds its title, author,
 * and year, plus a way to display those details neatly.
 *
 * @author Tengo
 */
public class Book {

    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title  = title;
        this.author = author;
        this.year   = year;
    }

    public String getTitle()  { return title; }
    public String getAuthor() { return author; }
    public int getYear()      { return year; }

    private static final String BOX_DIVIDER = "------------------------";

    // Prints this book's full details in a small boxed block - used when a
    // search finds a match
    public void displayDetails() {
        System.out.println(BOX_DIVIDER);
        System.out.printf("%-8s%s%n", "Title:", title);
        System.out.printf("%-8s%s%n", "Author:", author);
        System.out.printf("%-8s%s%n", "Year:", year);
        System.out.println(BOX_DIVIDER);
    }

    // Prints one row of this book, aligned to match the book list table
    public void displayRow() {
        System.out.printf("%-22s %-16s %s%n", title, author, year);
    }
}