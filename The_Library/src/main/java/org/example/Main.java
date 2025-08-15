package org.example;

import org.example.persistence.entity.Book;
import org.example.persistence.entity.service.BookService;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (SessionFactory sessionFactory = HibernateUtil.getSessionFactory()) {
            Session session = sessionFactory.openSession();
            System.out.println("A. View all available books");
            System.out.println("B. Add a new book");
            System.out.println("C. Update a book");
            System.out.println("D. Delete a book");
            System.out.println("Choose A, B, C or D to continue");
            Scanner scan = new Scanner(System.in);
            String Choice = scan.nextLine();
            Book book = new Book();

            switch (Choice) {

                case "a":
                case "A": {
                    System.out.println("You are currently viewing all the books.");
                    String all = "FROM Book";
                    Query query = session.createQuery(all);
                    List results = query.list();
                    System.out.println(results);
                    break;
                }
                case "b":
                case "B": {
                    System.out.println("You are currently adding a new book.");
                    BookService bookService = new BookService();
                    session.beginTransaction();
                    bookService.addBook(book);
                    session.getTransaction().commit();
                    System.out.println("Update completed. This book saved: " + book );
                    break;
                }
                case "c":
                case "C": {
                    System.out.println("You are currently updating a book.");
                    BookService bookService = new BookService();
                    bookService.alterBook(session);
                    System.out.println("Update completed.");
                    break;
                }
                case "d":
                case "D": {
                    System.out.println("You are currently deleting a book.");
                    BookService bookService = new BookService();
                    bookService.deleteBook(session);

                }
            }
        }
    }
}
