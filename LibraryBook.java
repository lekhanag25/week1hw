// Library Book Availability: Private title, isAvailable. Methods: borrowBook(), returnBook().
public class LibraryBook {
    private String title;
    private boolean isAvailable;

    // Constructor
    public LibraryBook(String title) {
        this.title = title;
        this.isAvailable = true; // Initially available
    }

    // Method to borrow book
    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book '" + title + "' has been borrowed.");
        } else {
            System.out.println("Book '" + title + "' is not available.");
        }
    }

    // Method to return book
    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Book '" + title + "' has been returned.");
        } else {
            System.out.println("Book '" + title + "' was not borrowed.");
        }
    }

    // Main method for demonstration
    public static void main(String[] args) {
        LibraryBook book = new LibraryBook("The Great Gatsby");
        book.borrowBook();
        book.borrowBook(); // Should fail
        book.returnBook();
        book.returnBook(); // Should indicate not borrowed
    }
}