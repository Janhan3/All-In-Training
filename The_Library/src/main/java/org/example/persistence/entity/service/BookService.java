package org.example.persistence.entity.service;

import org.example.HibernateUtil;
import org.example.persistence.entity.Author;
import org.example.persistence.entity.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.Scanner;

public class BookService {
    public void addBook(Book book) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Session session = sessionFactory.openSession();
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter the title of the book");
        String newTitle = scan.nextLine();
        book.setTitle(newTitle);
        System.out.println("Please enter the author of the book");
        String newWriter = scan.nextLine();
        Author author = new Author();
        author.setAuthor(newWriter);
        book.setAuthor(author);
        System.out.println("Please enter the publisher of the book");
        String newPublisher = scan.nextLine();
        book.setPublisher(newPublisher);
        session.beginTransaction();
        session.persist(book);
        session.persist(author);
        session.getTransaction().commit();
    }

    public void alterBook(Session session) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the ID of the book you want to update: ");
        long inputID = scan.nextLong();
        Book alteredBook = session.get(Book.class, inputID);
        scan.nextLine();
        System.out.print("Enter a new title: ");
        String title = scan.nextLine();
        System.out.print("Enter a new writer: ");
        String newWriter = scan.nextLine();
        scan.nextLine();
        System.out.print("Enter a new publisher: ");
        String publisher = scan.nextLine();
        alteredBook.setTitle(title);
        Author author = new Author();
        author.setAuthor(newWriter);
        alteredBook.setAuthor(author);
        alteredBook.setPublisher(publisher);
        session.beginTransaction();
        session.persist(alteredBook);
        session.persist(author);
        session.getTransaction().commit();

        }
    public void deleteBook(Session session) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the ID of the book you want to delete: ");
        long inputID = scan.nextLong();
        session.beginTransaction();
        Query query = session.createQuery("delete from Book where id = :value");
        query.setParameter("value", inputID);
        query.executeUpdate();
        session.getTransaction().commit();
    }
}
