package ro.ctamas.biblioteca.main;

import ro.ctamas.biblioteca.model.*;
import ro.ctamas.biblioteca.service.LibraryService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        LibraryService service = new LibraryService();
        Scanner scanner = new Scanner(System.in);

        service.addBook(new Book(1, "The First Book", "Geani"));
        service.addBook(new Book(2, "Second Book", "Fane"));

        service.addUser(new Student(1, "Ana", "A1"));
        service.addUser(new Librarian(2, "Admin"));

        int option;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add book");
            System.out.println("2. Show books");
            System.out.println("3. Sort books");
            System.out.println("4. Find book");
            System.out.println("5. Add user");
            System.out.println("6. Loan book");
            System.out.println("7. Return book");
            System.out.println("8. Show loans");
            System.out.println("0. Exit");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Id: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Author: ");
                    String author = scanner.nextLine();

                    service.addBook(new Book(id, title, author));
                    break;

                case 2:
                    service.showBooks();
                    break;

                case 3:
                    service.sortBooksByTitle();
                    System.out.println("Sorted");
                    break;

                case 4:
                    System.out.print("Title: ");
                    String t = scanner.nextLine();
                    service.findBookByTitle(t);
                    break;

                case 5:
                    System.out.print("Id: ");
                    int uid = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    service.addUser(new Student(uid, name, "A1"));
                    break;

                case 6:
                    System.out.print("Book id: ");
                    int bid = scanner.nextInt();

                    System.out.print("User id: ");
                    int usid = scanner.nextInt();

                    service.loanBook(bid, usid);
                    break;

                case 7:
                    System.out.print("Book id: ");
                    int rid = scanner.nextInt();
                    service.returnBook(rid);
                    break;

                case 8:
                    service.showLoans();
                    break;

                case 0:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid option");
            }

        } while (option != 0);
    }
}