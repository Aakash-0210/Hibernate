package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.model.Member;

public class AddMembers {

    public static void main(String[] args) {

        Configuration conf = new Configuration();
        conf.configure("hibernate.cfg.xml");

        SessionFactory factory = conf.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        try {

            Member m1 = new Member("Rahul Sharma", "Ahmedabad", 2022);
            Member m2 = new Member("Priya Patel", "Surat", 2023);
            Member m3 = new Member("Amit Verma", "Mumbai", 2024);
            Member m4 = new Member("Neha Singh", "Delhi", 2025);
            Member m5 = new Member("Rohan Mehta", "Pune", 2026);

            session.persist(m1);
            session.persist(m2);
            session.persist(m3);
            session.persist(m4);
            session.persist(m5);

            tx.commit();

            System.out.println("All 5 members added successfully.");

        } catch (Exception e) {

            tx.rollback();
            e.printStackTrace();

        } finally {

            session.close();
            factory.close();
        }
    }
}