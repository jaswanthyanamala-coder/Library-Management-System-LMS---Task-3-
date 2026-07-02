import java.util.ArrayList;

public class Library {

    // List to store books
    private ArrayList<Book> books;

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Add a new book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        System.out.println("\n========== BOOK LIST ==========");

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Search book by ID
    public Book searchBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                return book;
            }

        }

        return null;
    }

    // Issue a book
    public void issueBook(int bookId) {

        Book book = searchBook(bookId);

        if (book == null) {

            System.out.println("Book not found.");
            return;

        }

        if (book.isIssued()) {

            System.out.println("Book is already issued.");

        } else {

            book.issueBook();
            System.out.println("Book issued successfully.");

        }

    }

    // Return a book
    public void returnBook(int bookId) {

        Book book = searchBook(bookId);

        if (book == null) {

            System.out.println("Book not found.");
            return;

        }

        if (!book.isIssued()) {

            System.out.println("Book is already available.");

        } else {

            book.returnBook();
            System.out.println("Book returned successfully.");

        }

    }

}