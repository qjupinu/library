package ro.ctamas.biblioteca.model;

public class Loan {
    private int id;
    private Book book;
    private User user;

    public Loan(int id, Book book, User user) {
        this.id = id;
        this.book = book;
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public User getUser() {
        return user;
    }
}