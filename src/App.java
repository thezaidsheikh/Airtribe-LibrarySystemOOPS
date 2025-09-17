import java.util.List;

import Book.Book;
import Library.LendingProcess;
import Library.Library;
import Library.LibraryFactory;
import Patron.Patron;

public class App {
    public static void main(String[] args) throws Exception {
        // Create Library
        Library library1 = LibraryFactory.createLibrary();
        
        // Create Patrons
        Patron patron = LibraryFactory.createPatron("John Doe", "123 Main St", "555-1234", "john.doe@example.com");
        Patron patron2 = LibraryFactory.createPatron("Zaid Qureshi", "123 Main St", "555-12345", "zaid.qureshi@example.com");

        // Create Books
        Book book = LibraryFactory.createBook("The Great Gatsby", "F. Scott Fitzgerald", "1925");
        Book book2 = LibraryFactory.createBook("The Catcher in the Rye", "J.D. Salinger", "1951");
        Book book3 = LibraryFactory.createBook("Rich Dad Poor Dad", "Robert Kiyosaki", "2000");
        Book book4 = LibraryFactory.createBook("The Alchemist", "Paulo Coelho", "1988");
        Book book5 = LibraryFactory.createBook("The Secret", "Rhonda Byrne", "2000");
        Book book6 = LibraryFactory.createBook("The 4-Hour Work Week", "Timothy Ferriss", "2007");
        Book book7 = LibraryFactory.createBook("The 7 Habits of Highly Effective People", "Stephen Covey", "1990");
        Book book8 = LibraryFactory.createBook("The Power of Habit", "Charles Duhigg", "2012");
        Book book9 = LibraryFactory.createBook("The Road", "Cormac McCarthy", "2006");
        Book book10 = LibraryFactory.createBook("The Shining", "Stephen King", "1977");
        Book book11 = LibraryFactory.createBook("The Stand", "Stephen King", "1978");
        Book book12 = LibraryFactory.createBook("The Dark Tower Series", "Stephen King", "2004");
        

        
        // Add Patrons to Library
        library1.addPatron(patron);
        library1.addPatron(patron2);

        // Add Books to Library
        library1.addBook(book);
        library1.addBook(book2);
        library1.addBook(book3);
        library1.addBook(book4);
        library1.addBook(book5);
        library1.addBook(book6);
        library1.addBook(book7);
        library1.addBook(book8);
        library1.addBook(book9);
        library1.addBook(book10);
        library1.addBook(book11);
        library1.addBook(book12);
        
        // Lending Process
        LendingProcess lendingProcess = LibraryFactory.createLendingProcess(patron, book);
        LendingProcess lendingProcess2 = LibraryFactory.createLendingProcess(patron2, book2);
        LendingProcess lendingProcess3 = LibraryFactory.createLendingProcess(patron2, book3);
        
        // Issue Book
        library1.assignBook(lendingProcess);
        library1.assignBook(lendingProcess2);
        library1.assignBook(lendingProcess3);

        // Print Lending Processes
        library1.printLendingProcesses();

        // Return Book
        library1.returnBook(lendingProcess3);
        // library1.returnBook(patron2, book2);
        // library1.returnBook(patron2, book3);

        // Print Lending Processes
        library1.printLendingProcesses();

        // Search Book by Author
        List<Book> books = library1.searchBookByAuthor("Stephen");
        library1.printBooks(books);
        
        // Search Book by Title
        List<Book> books2 = library1.searchBookByTitle("The Great Gatsby");
        library1.printBooks(books2);
                
    }
}
