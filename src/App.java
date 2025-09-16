import Book.Book;
import Library.Library;
import Patron.Patron;

public class App {
    public static void main(String[] args) throws Exception {
        Library library1 = new Library();
        Patron patron = new Patron("John Doe", "123 Main St", "555-1234", "john.doe@example.com");
        Book book = new Book("The Great Gatsby", "F. Scott Fitzgerald", "1925");
        library1.addPatron(patron);
        library1.addBook(book);
        library1.assignBook(patron, book);
        library1.returnBook(patron, book);
    }
}
