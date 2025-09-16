package Library;

import java.util.Date;
import java.util.List;
import java.util.Random;

import Book.Book;
import Patron.Patron;

public class LendingProcess {
    private final int recordId;
    private final Patron patron;
    private final Book book;
    private final Date issueDate;
    private final Date returnDate;
    private LendingStatusEnum status;

    public LendingProcess(Patron patron, Book book) {
        this.recordId = new Random().nextInt(1000000);
        this.patron = patron;
        this.book = book;
        this.issueDate = new Date();
        this.returnDate = null;
        this.status = LendingStatusEnum.issued;
    }

    // public void returnBook() {
    //     this.returnDate = new Date();
    //     this.status = LendingStatusEnum.returned;
    // }
}
