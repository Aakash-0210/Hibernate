package com.utils;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

	
	Configuration conf = null;
	 SessionFactory fact = null;
	 Session session = null;
	public Session getSession() {
		 conf = new Configuration();
		 conf.configure("hibernate.cfg.xml");
		 fact = conf.buildSessionFactory();
		 session = fact.openSession();
		 return session;
	}
	
	
}
