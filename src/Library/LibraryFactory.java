package Library;

import Book.Book;
import Patron.Patron;

abstract class Factory<T> {
    public abstract T create();
}

// Simple Factory Pattern 
public class LibraryFactory {

    public static final Book createBook(String title, String author, String publishYear) {
        return new Book(title, author, publishYear);
    }

    public static final Patron createPatron(String name, String address, String phoneNumber, String email) {
        return new Patron(name, address, phoneNumber, email);
    }

    public static final LendingProcess createLendingProcess(Patron patron, Book book) {
        return new LendingProcess(patron, book);
    }

    public static final Library createLibrary() {
        return new Library();
    }
}