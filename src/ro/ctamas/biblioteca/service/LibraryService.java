package ro.ctamas.biblioteca.service;

import ro.ctamas.biblioteca.model.*;

import java.util.*;

public class LibraryService {

    private List<Book> books = new ArrayList<>();
    private Map<Integer, User> users = new HashMap<>();
    private List<Loan> loans = new ArrayList<>();

    private int loanId = 1;

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getId() == book.getId()) {
                System.out.println("Book id already exists");
                return;
            }
        }
        books.add(book);
    }

    public void removeBook(int id) {
        books.removeIf(b -> b.getId() == id);
    }

    public void showBooks() {
        for (Book b : books) {
            System.out.println(b.getId() + " " + b.getTitle() + " " + b.getAuthor() + " " + b.isAvailable());
        }
    }

    public void findBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Found: " + b.getTitle());
                return;
            }
        }
        System.out.println("Book not found");
    }

    public void sortBooksByTitle() {
        books.sort(Comparator.comparing(Book::getTitle));
    }

    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    public void showUsers() {
        for (User u : users.values()) {
            System.out.println(u.getId() + " " + u.getName());
        }
    }

    public void loanBook(int bookId, int userId) {
        Book book = null;

        for (Book b : books) {
            if (b.getId() == bookId) {
                book = b;
                break;
            }
        }

        if (book == null || !book.isAvailable()) {
            System.out.println("Book not available");
            return;
        }

        User user = users.get(userId);

        if (user == null) {
            System.out.println("User not found");
            return;
        }

        book.setAvailable(false);
        loans.add(new Loan(loanId++, book, user));

        System.out.println("Book loaned");
    }

    public void returnBook(int bookId) {
        for (Loan l : loans) {
            if (l.getBook().getId() == bookId) {
                l.getBook().setAvailable(true);
                System.out.println("Book returned");
                return;
            }
        }

        System.out.println("Loan not found");
    }

    public void showLoans() {
        for (Loan l : loans) {
            System.out.println(
                    l.getId() + " " +
                            l.getBook().getTitle() + " -> " +
                            l.getUser().getName()
            );
        }
    }
}