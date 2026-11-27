
import java.util.Scanner;

class Book {
    int bookID;
    String title, author;
    double price;
    static int count = 0;

    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs." + price);
    }

    void search(int id) {
        if (bookID == id)
            display();
        else
            System.out.println("Book ID not found.");
    }

    void search(String t) {
        if (title.equalsIgnoreCase(t))
            display();
        else
            System.out.println("Title not found.");
    }

    Book costlier(Book b) {
        if (price >= b.price)
            return this;
        else
            return b;
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book b1 = new Book(101, "Java", "James", 450);
        Book b2 = new Book(102, "Python", "Guido", 550);

        System.out.println("Book 1 Details:");
        b1.display();
        
        System.out.println("\nSearch by Book ID:");
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        b1.search(id);

        sc.nextLine();
        System.out.println("\nSearch by Title:");
        System.out.print("Enter title: ");
        String t = sc.nextLine();
        b2.search(t);

        Book b = b1.costlier(b2);
        System.out.println("\nCostlier Book:");
        b.display();

        System.out.println("\nTotal books created: " + Book.count);
        sc.close();
        System.out.println("Submitted by: Apeksha Ashok Gaonkar - 1WA25CS038");
    }
}
