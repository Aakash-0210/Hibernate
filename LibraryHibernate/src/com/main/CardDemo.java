package com.main;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Member;

public class CardDemo {
public static void main(String[] args) {
	 Configuration conf = new Configuration();
	    conf.configure("hibernate.cfg.xml");

	    SessionFactory factory = conf.buildSessionFactory();
	    Session session = factory.openSession();

	    Transaction tx = session.beginTransaction();
	    LibraryCard libCard = new LibraryCard();
	    libCard.setCardNumber("BF-19013");
	    libCard.setValidYear(40);
	    
	    
	    Member member = new Member();
	    member.setCity("Gandhinagar");
	    member.setFullName("mena Patel");
	    member.setJoinedYear(23);
	    member.setLb(libCard);
	    session.persist(member);
	    
}
}
