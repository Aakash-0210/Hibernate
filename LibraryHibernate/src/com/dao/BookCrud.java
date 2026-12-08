package com.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.model.Book;
import com.utils.HibernateUtil;

public class BookCrud {

   
    public void addBook(Book book) {

        try (Session session = HibernateUtil.getSession()) {

            Transaction tx = session.beginTransaction();

            try {
                session.persist(book);

                tx.commit();

                System.out.println("Book added successfully");

            } catch (Exception e) {

                if (tx.isActive()) {
                    tx.rollback();
                }

              e.printStackTrace();
            }
        }
    }

    
    public Book readBook(int bookId) {

        try (Session session = HibernateUtil.getSession()) {

            Transaction tx = session.beginTransaction();

            try {
                Book book = session.find(Book.class, bookId);

                tx.commit();

                return book;

            } catch (Exception e) {

                if (tx.isActive()) {
                    tx.rollback();
                }

               e.printStackTrace();
            }
        }
        return null;
    }

   
    public void raisePrice(int bookId, double percentage) {

        try (Session session = HibernateUtil.getSession()) {

            Transaction tx = session.beginTransaction();

            try {
                Book book = session.find(Book.class, bookId);

                if (book != null) {

                    double newPrice = book.getPrice()
                            + (book.getPrice() * percentage / 100);

                    book.setPrice(newPrice);

                    tx.commit();

                    System.out.println("Price updated successfully");

                } else {

                    tx.commit();

                    System.out.println("Book not found");
                }

            } catch (Exception e) {

                if (tx.isActive()) {
                    tx.rollback();
                }

               e.printStackTrace();
            }
        }
    }

    // DELETE
    public void deleteBook(int bookId) {

        try (Session session = HibernateUtil.getSession()) {

            Transaction tx = session.beginTransaction();

            try {
                Book book = session.find(Book.class, bookId);

                if (book != null) {

                    session.remove(book);

                    tx.commit();

                    System.out.println("Book removed successfully");

                } else {

                    tx.commit();

                    System.out.println("Book not found");
                }

            } catch (Exception e) {

                if (tx.isActive()) {
                    tx.rollback();
                }

               e.printStackTrace();
            }
        }
    }
}