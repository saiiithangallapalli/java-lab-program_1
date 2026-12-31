
class Book {
    String title;
    String author;
    double price;

    // Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterised Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 200.0;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs." + price);
        System.out.println("--------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Java Programming", "James Gosling", 500.0);
        Book b3 = new Book("Python Basics", "John Smith");

        System.out.println("Book 1:");
        b1.display();

        System.out.println("Book 2:");
        b2.display();

        System.out.println("Book 3:");
        b3.display();
    }
}
