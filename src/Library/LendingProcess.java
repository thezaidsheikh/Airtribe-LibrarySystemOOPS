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
    private Date issueDate;
    private Date returnDate;
    private LendingStatusEnum status;

    public LendingProcess(Patron patron, Book book) {
        this.recordId = new Random().nextInt(1000000);
        this.patron = patron;
        this.book = book;
        this.issueDate = new Date();
        this.returnDate = null;
        this.status = LendingStatusEnum.issued;
    }

    public int getRecordId() {
        return recordId;
    }

    public Patron getPatron() {
        return patron;
    }

    public Book getBook() {
        return book;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public LendingStatusEnum getStatus() {
        return status;
    }

    public void setStatus(LendingStatusEnum status) {
        this.status = status;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
    
    @Override
    public String toString() {
        return "[recordId=" + recordId + ", patron=" + patron.getName() + ", book=" + book.getTitle() + ", issueDate=" + issueDate + ", returnDate=" + returnDate + ", status=" + status + "]";
    }
    
}
