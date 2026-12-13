import java.util.ArrayList;

class Library {
    ArrayList<String> books = new ArrayList<>();

    // Add book
    void addBook(String book) {
        books.add(book);
        System.out.println(book + " added successfully");
    }

    // Display books
    void displayBooks() {
        System.out.println("Available Books:");
        for (String book : books) {
            System.out.println(book);
        }
    }

    // Issue book
    void issueBook(String book) {
        if (books.contains(book)) {
            books.remove(book);
            System.out.println(book + " issued successfully");
        } else {
            System.out.println("Book not available");
        }
    }

    // Return book
    void returnBook(String book) {
        books.add(book);
        System.out.println(book + " returned successfully");
    }
}

public class Main {
    public static void main(String[] args) {
        Library l = new Library();
        l.addBook("Python");
        l.addBook("Java");
        l.displayBooks();
        l.issueBook("Python");
        l.displayBooks();
        l.returnBook("Python");
        l.displayBooks();
    }
}