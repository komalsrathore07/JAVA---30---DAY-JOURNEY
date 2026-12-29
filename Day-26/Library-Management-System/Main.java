
import java.util.ArrayList;
import java.util.Scanner;

class Book {

    private int id;
    private String title;
    private String author;
    private boolean issued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public void displayBook() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " +
                (issued ? "Issued" : "Available"));
        System.out.println("----------------------");
    }
}

class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Load default books without printing success messages
    public void initializeBooks() {
        books.add(new Book(101, "Java Programming", "James Gosling"));
        books.add(new Book(102, "Python Basics", "Guido van Rossum"));
        books.add(new Book(103, "Data Structures", "Mark Allen"));
    }

    // Add a new book
    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getId() == book.getId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Display all books
    public void showBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Issue a book
    public void issueBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                if (book.isIssued()) {
                    System.out.println("Book already issued!");
                } else {
                    book.setIssued(true);
                    System.out.println("Book issued successfully!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Return a book
    public void returnBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                if (!book.isIssued()) {
                    System.out.println("Book was not issued!");
                } else {
                    book.setIssued(false);
                    System.out.println("Book returned successfully!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        // Initialize default books silently
        library.initializeBooks();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Show All Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Add New Book");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.showBooks();
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    library.issueBook(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    library.returnBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(id, title, author));
                    break;

                case 0:
                    System.out.println("Thank you for using the Library!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
