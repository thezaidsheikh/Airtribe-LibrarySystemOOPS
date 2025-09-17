package Book;

import java.util.Random;

public class Book {
    private String title;
    private String author;
    private int ISBN;
    private BookStatusEnum status;
    private String publishYear;

    public Book(String title, String author, String publishYear) {
        this.title = title;
        this.author = author;
        this.ISBN = new Random().nextInt(1000000);
        this.status = BookStatusEnum.available;
        this.publishYear = publishYear;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getISBN() {
        return ISBN;
    }

    public BookStatusEnum getStatus() {
        return status;
    }

    public String getPublishYear() {
        return publishYear;
    }

    public void setStatus(BookStatusEnum status) {
        this.status = status;
    }

}
