package com.harshitha.libraryproject;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class BookDAO {

    private SessionFactory sessionFactory;

    public BookDAO() {
        sessionFactory = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    public void save(Book b) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(b);

        tx.commit();
        session.close();

        System.out.println("Book Added Successfully");
    }

    public void getAllBooks() {

        Session session = getSession();

        Query<Book> query =
                session.createQuery("from Book", Book.class);

        List<Book> books = query.list();

        for (Book b : books) {

            System.out.println("\nBook ID : " + b.getBookId());
            System.out.println("Title : " + b.getTitle());
            System.out.println("Author : " + b.getAuthor());
            System.out.println("Category : " + b.getCategory());
            System.out.println("Price : " + b.getPrice());
            System.out.println("Available Copies : " + b.getAvailableCopies());
        }

        session.close();
    }

    public void getBookById(int id) {

        Session session = getSession();

        Book b = session.get(Book.class, id);

        if (b != null) {

            System.out.println("\nBook ID : " + b.getBookId());
            System.out.println("Title : " + b.getTitle());
            System.out.println("Author : " + b.getAuthor());
            System.out.println("Category : " + b.getCategory());
            System.out.println("Price : " + b.getPrice());
            System.out.println("Available Copies : " + b.getAvailableCopies());

        } else {
            System.out.println("Book Not Found");
        }

        session.close();
    }

    public void updateBook(int id,
                           String title,
                           String author,
                           String category,
                           double price,
                           int copies) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Book b = session.get(Book.class, id);

        if (b != null) {

            b.setTitle(title);
            b.setAuthor(author);
            b.setCategory(category);
            b.setPrice(price);
            b.setAvailableCopies(copies);

            session.merge(b);

            System.out.println("Book Updated Successfully");
        } else {
            System.out.println("Book Not Found");
        }

        tx.commit();
        session.close();
    }

    public void deleteBook(int id) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Book b = session.get(Book.class, id);

        if (b != null) {

            session.remove(b);

            System.out.println("Book Deleted Successfully");
        } else {
            System.out.println("Book Not Found");
        }

        tx.commit();
        session.close();
    }
}