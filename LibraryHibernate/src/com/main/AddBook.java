package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Book;

public class AddBook {
     AddBook() {
	 Configuration conf = new Configuration();
	 conf.configure("hibernate.cfg.xml");
	 SessionFactory fact = conf.buildSessionFactory();
	 Session session = fact.openSession();
	 Transaction tr = session.beginTransaction();
	 
	 Book book1 = new Book();
	 book1.setBookId(101);
	 book1.setTitle("Atomic Habits");
	 book1.setAuthor("James Clear");
	 book1.setPrice(450);

	 Book book2 = new Book();
	 book2.setBookId(102);
	 book2.setTitle("Deep Work");
	 book2.setAuthor("Cal Newport");
	 book2.setPrice(550);

	 Book book3 = new Book();
	 book3.setBookId(103);
	 book3.setTitle("The Psychology of Money");
	 book3.setAuthor("Morgan Housel");
	 book3.setPrice(350);

	 Book book4 = new Book();
	 book4.setBookId(104);
	 book4.setTitle("Clean Code");
	 book4.setAuthor("Robert Martin");
	 book4.setPrice(750);

	 Book book5 = new Book();
	 book5.setBookId(105);
	 book5.setTitle("The Alchemist");
	 book5.setAuthor("Paulo Coelho");
	 book5.setPrice(250);

	 Book book6 = new Book();
	 book6.setBookId(106);
	 book6.setTitle("Ikigai");
	 book6.setAuthor("Hector Garcia and Francesc Miralles");
	 book6.setPrice(400);
	 
	 session.persist(book1);
	 session.persist(book2);
	 session.persist(book3);
	 session.persist(book4);
	 session.persist(book5);
	 session.persist(book6);
	 
	
	 
	 Book[] books = {book1,book2,book3,book4,book5,book6};
	
	 for(Book book : books) {
		session.persist(book);  
	 }
	 tr.commit();
	 session.close();
	 
 }
}
