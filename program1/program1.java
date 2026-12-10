class Book {

    // Data members
    int bookId;
    String title;
    String author;
    double price;

    // Static member to count total books
    static int totalBooks = 0;

    // Constructor
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;

        totalBooks++;
    }

    // Method to display book information
    void display() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : ₹" + price);
        System.out.println("-------------------------");
    }

    // search() overloaded - search by Book ID
    void search(int id) {
        if (bookId == id) {
            System.out.println("Book found by ID:");
            display();
        }
    }

    // search() overloaded - search by Title
    void search(String title) {
        if (this.title.equalsIgnoreCase(title)) {
            System.out.println("Book found by Title:");
            display();
        }
    }

    // Method to compare two books
    Book costlierBook(Book b) {
        if (this.price > b.price)
            return this;
        else
            return b;
    }
}


// Main class
public class Main {
    public static void main(String[] args) {

        // Creating multiple Book objects
        Book b1 = new Book(101, "Java Programming",
                "James Gosling", 650);

        Book b2 = new Book(102, "Python Basics",
                "Guido van Rossum", 550);

        Book b3 = new Book(103, "Data Structures",
                "Mark Allen Weiss", 750);

        // Display all books
        System.out.println("===== BOOK DETAILS =====");

        b1.display();
        b2.display();
        b3.display();

        // Search by Book ID
        System.out.println("===== SEARCH BY ID =====");
        b1.search(101);

        // Search by Title
        System.out.println("===== SEARCH BY TITLE =====");
        b2.search("Python Basics");

        // Find costlier book
        System.out.println("===== COSTLIER BOOK =====");

        Book costlier = b1.costlierBook(b3);

        System.out.println("Costlier book is:");
        costlier.display();

        // Display total number of books
        System.out.println("Total books created: " + Book.totalBooks);
    }
}
