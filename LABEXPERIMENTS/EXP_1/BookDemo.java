package LABEXPERIMENTS.EXP_1;

class LibraryBook {
    String title;
    String author;
    int price;

    // default constructor
    LibraryBook() {
        title = "Not given";
        author = "Not given";
        price = 0;
    }

    // parameterised constructor
    LibraryBook(String t, String a, int p) {
        title = t;
        author = a;
        price = p;
    }

    // overloaded constructor (only title and author)
    LibraryBook(String t, String a) {
        title = t;
        author = a;
        price = 100;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

public class BookDemo {
    public static void main(String[] args) {
        LibraryBook b1 = new LibraryBook();
        LibraryBook b2 = new LibraryBook("Wings of Fire", "Abdul Kalam", 300);
        LibraryBook b3 = new LibraryBook("The Guide", "R K Narayan");

        System.out.println("Default constructor:");
        b1.display();

        System.out.println("Parameterised constructor:");
        b2.display();

        System.out.println("Overloaded constructor:");
        b3.display();
    }
}
