package com.main;



import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.model.Book;
import com.utils.HibernateUtil;

public class BookPage {
public static void main(String[] args) {
	String hql = "FROM Book ORDER BY title ASC";
	Scanner sc = new Scanner(System.in);

	System.out.println("Enter page number:");
	int page = sc.nextInt();
	int pagesize = 4;
	int offset = (page -1) * pagesize;
	Session session = HibernateUtil.getSession();
	Query<Book> query = session.createQuery(hql,Book.class);

	query.setFirstResult(offset);
	query.setMaxResults(pagesize);
	
List<Book> books = query.getResultList();
if (books.isEmpty()) {
    System.out.println("No more books");
} else {
    for (Book book : books) {
        System.out.println(book.getTitle());
    }
}
}
}
