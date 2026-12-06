package com.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Book;

public class LibrarySeeder {
public static void main(String[] args) {

    Configuration conf = new Configuration();
    conf.configure("hibernate.cfg.xml");

    SessionFactory factory = conf.buildSessionFactory();
    Session session = factory.openSession();

    Transaction tx = session.beginTransaction();
    List<Book> books = new ArrayList<>();

    books.add(new Book("The Alchemist", "Paulo Coelho", "BK-001", "Fiction", 350));
    books.add(new Book("1984", "George Orwell", "BK-002", "Fiction", 299));
    books.add(new Book("The Hobbit", "J.R.R. Tolkien", "BK-003", "Fiction", 550));
    books.add(new Book("A Brief History of Time", "Stephen Hawking", "BK-004", "Science", 450));
    books.add(new Book("Cosmos", "Carl Sagan", "BK-005", "Science", 650));
    books.add(new Book("The Selfish Gene", "Richard Dawkins", "BK-006", "Science", 750));
    books.add(new Book("Indian Cookery", "Madhur Jaffrey", "BK-007", "Cooking", 500));
    books.add(new Book("The Food Lab", "J. Kenji Lopez-Alt", "BK-008", "Cooking", 900));
    books.add(new Book("Atomic Habits", "James Clear", "BK-009", "Self Help", 600));
    books.add(new Book("Deep Work", "Cal Newport", "BK-010", "Self Help", 499));
    
    for(Book b: books) {
        session.persist(b);

    	
    }
    tx.commit();
}
}
