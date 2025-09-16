package Library;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import Book.Book;
import Book.BookStatusEnum;
import Patron.Patron;

public class Library {
    private final List<Patron> patrons;
    private final Map<BookStatusEnum, Set<Book>> books;
    private final Map<LendingStatusEnum, Set<LendingProcess>> lendingProcesses;

    public Library() {
        this.patrons = new ArrayList<>();
        this.books = new HashMap<>();
        this.lendingProcesses = new HashMap<>();
        for (BookStatusEnum status : BookStatusEnum.values()) {
            this.books.put(status, new HashSet<>());
        }
        for (LendingStatusEnum status : LendingStatusEnum.values()) {
            this.lendingProcesses.put(status, new HashSet<>());
        }
    }

    public List<Patron> getPatrons() {
        return patrons;
    }

    public Map<BookStatusEnum, Set<Book>> getBooks() {
        return books;
    }

    public void addPatron(Patron patron) {
        patrons.add(patron);
    }

    public void addBook(Book book) {
        this.books.get(book.getStatus()).add(book);
    }

    public void assignBook(Patron patron, Book book) {
        if (book.getStatus() != BookStatusEnum.available) {
            throw new IllegalArgumentException("Book is not available for lending");
        }
        book.setStatus(BookStatusEnum.borrowed);
        this.lendingProcesses.get(LendingStatusEnum.issued).add(new LendingProcess(patron, book));
        this.books.get(book.getStatus()).remove(book);
        this.books.get(book.getStatus()).add(book);
    }

    public void returnBook(Patron patron, Book book) {
        if (book.getStatus() != BookStatusEnum.borrowed) {
            throw new IllegalArgumentException("Book is not borrowed yet");
        }
        book.setStatus(BookStatusEnum.available);

        this.lendingProcesses.get(LendingStatusEnum.issued).remove(new LendingProcess(patron, book));
        this.lendingProcesses.get(LendingStatusEnum.returned).add(new LendingProcess(patron, book));
        this.books.get(book.getStatus()).remove(book);
        this.books.get(book.getStatus()).add(book);
    }
}
