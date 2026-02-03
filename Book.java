// Book Class: Create a Book class with title, author, price. Create 3 book objects and display all details.
public class Book {
    String title;
    String author;
    double price;

    // Constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display details
    public void displayDetails() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: $" + price);
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Book book1 = new Book("1984", "George Orwell", 15.99);
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 12.50);
        Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 10.75);

        System.out.println("Book Details:");
        book1.displayDetails();
        book2.displayDetails();
        book3.displayDetails();
    }
}