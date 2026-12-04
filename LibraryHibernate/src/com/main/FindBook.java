package com.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.model.Book;
import com.utils.HibernateUtil;

public class FindBook {

	
	FindBook (){
		Session session = new HibernateUtil().getSession();
		Transaction tr = session.beginTransaction();
		Book book = session.find(Book.class, 193);
		if(book != null) {
			
			System.out.println(book.getTitle());
			System.out.println(book.getAuthor());

			
		}else {
			System.out.println("Book not found");
		}
	}
}
