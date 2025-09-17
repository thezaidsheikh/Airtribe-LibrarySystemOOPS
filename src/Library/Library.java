package Library;

import java.util.ArrayList;
import java.util.Date;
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

    // Issue Book
    public void assignBook(LendingProcess lendingProcess) {
        if (lendingProcess.getBook().getStatus() != BookStatusEnum.available) {
            throw new IllegalArgumentException("Book is not available for lending");
        }
        lendingProcess.getBook().setStatus(BookStatusEnum.borrowed);
        lendingProcess.setStatus(LendingStatusEnum.issued);
        lendingProcess.setIssueDate(new Date());
        this.lendingProcesses.get(LendingStatusEnum.issued).add(lendingProcess);
        this.books.get(lendingProcess.getBook().getStatus()).remove(lendingProcess.getBook());
        this.books.get(lendingProcess.getBook().getStatus()).add(lendingProcess.getBook());
    }

    // Return Book
    public void returnBook(LendingProcess lendingProcess) {
        if (lendingProcess.getBook().getStatus() != BookStatusEnum.borrowed) {
            throw new IllegalArgumentException("Book is not borrowed yet");
        }
        lendingProcess.getBook().setStatus(BookStatusEnum.available);
        lendingProcess.setStatus(LendingStatusEnum.returned);
        lendingProcess.setReturnDate(new Date());
        
        this.lendingProcesses.get(LendingStatusEnum.issued).remove(lendingProcess);
        this.lendingProcesses.get(LendingStatusEnum.returned).add(lendingProcess);
        this.books.get(lendingProcess.getBook().getStatus()).remove(lendingProcess.getBook());
        this.books.get(lendingProcess.getBook().getStatus()).add(lendingProcess.getBook());
    }

    // Search available Book By Author
    public List<Book> searchBookByAuthor(String name) {
        return this.books.get(BookStatusEnum.available).stream().filter(book -> book.getAuthor().contains(name)).toList();
    }

    // Search available Book By Title
    public List<Book> searchBookByTitle(String title) {
        return this.books.get(BookStatusEnum.available).stream().filter(book -> book.getTitle().contains(title)).toList();
    }

    public void printBooks(List<Book> books) {
        System.out.println("\nBooks:");
        for (Book book : books) {
            System.out.println(book.getTitle() + " by " + book.getAuthor() + " (" + book.getISBN() + ")" + " - " + book.getPublishYear());
        }
    }

    public void printLendingProcesses() {
        System.out.println("\nLending Processes:");
        for (LendingProcess lendingProcess : lendingProcesses.get(LendingStatusEnum.issued)) {
            System.out.println(lendingProcess.toString());
        }
        for (LendingProcess lendingProcess : lendingProcesses.get(LendingStatusEnum.returned)) {
            System.out.println(lendingProcess.toString());
        }
    }
}
