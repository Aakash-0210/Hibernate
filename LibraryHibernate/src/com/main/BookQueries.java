package com.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.model.Book;
import com.utils.HibernateUtil;

public class BookQueries {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter book category:");
	String category = sc.nextLine();
	String hql = "FROM Book WHERE category = :cat ORDER BY price DESC";
	Session session = HibernateUtil.getSession();
	Query<Book> query = session.createQuery(hql, Book.class);
	query.setParameter("cat", category);
	List<Book> books = query.getResultList();
	if(books.isEmpty()){
		System.out.println("Book not found");
	}else {
		for(Book b :books) {
			System.out.println(b.getTitle());
			System.out.println(b.getAuthor());
			System.out.println(b.getPrice());
		}
	}
}
}
