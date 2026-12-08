package com.utils;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	static final Configuration  conf;
	 static final SessionFactory fact;
	 
	 
	static {
		conf = new Configuration();
		    conf.configure("hibernate.cfg.xml");
		    fact = conf.buildSessionFactory();
	}
	
	public static Session getSession() {
		return fact.openSession();
		
	}
	
	
}
