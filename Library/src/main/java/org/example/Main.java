package org.example;


import org.example.service.BookService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Objects;
import java.util.Scanner;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.util.List;

import org.hibernate.query.Query;


class books {
    @Id
    @Column(name = "bookId")
    private int id;
    @Column(name = "Title")
    private String title;
    @Column(name = "Writer")
    private String writer;
    @Column(name = "Publisher")
    private String publisher;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getWriter() {
        return writer;
    }

    public void setWriter(String writer) {
        this.writer = writer;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        try (SessionFactory sessionFactory = configuration.buildSessionFactory()) {
            System.out.println("A. View all available books");
            System.out.println("B. Add a new book");
            System.out.println("C. Update a book");
            String Choice = scan.nextLine();

            Session session = sessionFactory.openSession();
            if (Objects.equals(Choice, "A") || Objects.equals(Choice, "a")) {
                String all = "FROM books";
                Query query = session.createQuery(all);
                List results = query.list();
                System.out.println(results);
            } else if (Choice == "B" || Choice == "b") {
                BookService book = new BookService();
                book.save(book);
                System.out.println("Please enter the id of the book");
                int newId = scan.nextInt();
                book.setId(newId);
                System.out.println("Please enter the title of the book");
                String newTitle = scan.nextLine();
                book.setTitle(newTitle);
                System.out.println("Please enter the writer of the book");
                String newWriter = scan.nextLine();
                book.setWriter(newWriter);
                System.out.println("Please enter the publisher of the book");
                String newPublisher = scan.nextLine();
                book.setPublisher(newPublisher);
                session.beginTransaction();
                session.persist(book);
                session.getTransaction().commit();
            } else if (Choice == "C" || Choice == "c") {


            }
        }
    }
}