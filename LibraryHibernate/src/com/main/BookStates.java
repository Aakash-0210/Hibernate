package com.main;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Book;

public class BookStates {
public static void main(String[] args) {
	 Configuration conf = new Configuration();
     conf.configure("hibernate.cfg.xml");

     SessionFactory factory = conf.buildSessionFactory();
     Session session = factory.openSession();

     Transaction tx = session.beginTransaction();

 Book book1 = new Book();
	 System.out.println(book1.getBookId() +" "+ session.contains(book1));
	 session.persist(book1);
	 book1.setTitle("mecmi Habits");
	 book1.setAuthor("James Clear");
	 book1.setPrice(450);
	
	 System.out.println(book1.getBookId() +" "+ session.contains(book1));
	 book1.setPrice(750.0);

}
}
