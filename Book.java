public class Book {

    // Instance variables
    private int bookId;
    private String title;
    private String author;
    private boolean issued;

    // Constructor
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    // Getter methods
    public int getBookId() {
        return bookId;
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

    // Issue the book
    public void issueBook() {
        issued = true;
    }

    // Return the book
    public void returnBook() {
        issued = false;
    }

    // Display book details
    public void displayBook() {

        System.out.println("----------------------------------");
        System.out.println("Book ID : " + bookId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);

        if (issued) {
            System.out.println("Status  : Issued");
        } else {
            System.out.println("Status  : Available");
        }

        System.out.println("----------------------------------");
    }
}