package Patron;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import Book.Book;

public class Patron {
    private int membershipNumber;
    private String name;
    private String address;
    private String phoneNumber;
    private String email;   
    private List<Book> borrowedBooks;
    private List<Book> borrowedHistory;
    
    public Patron(String name, String address, String phoneNumber, String email) {
        this.borrowedBooks = new ArrayList<>();
        this.borrowedHistory = new ArrayList<>();
        this.membershipNumber = new Random().nextInt(1000000);
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public int getMembershipNumber() {
        return membershipNumber;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }
    
    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
    
    public List<Book> getBorrowedHistory() {
        return borrowedHistory;
    }
}
