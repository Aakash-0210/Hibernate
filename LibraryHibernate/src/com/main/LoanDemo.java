package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Book;
import com.model.Loan;
import com.model.Member;

public class LoanDemo {
public static void main(String[] args) {
	Configuration conf = new Configuration();
    conf.configure("hibernate.cfg.xml");

    SessionFactory factory = conf.buildSessionFactory();
    Session session = factory.openSession();

    Transaction tx = session.beginTransaction();
    
    Member member = session.find(Member.class, 1);

    Book book1 = session.find(Book.class, 1);
    Book book2 = session.find(Book.class, 2);
    Book book3 = session.find(Book.class, 3);
    
    Loan loan1 = new Loan();

    loan1.setDaysKept(5);
    loan1.setReturned(false);
    loan1.setMember(member);
    loan1.setBook(book1);
    session.persist(loan1);
    tx.commit();
}
}
