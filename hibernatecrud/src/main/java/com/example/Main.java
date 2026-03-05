package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        Student s = new Student();
        s.setSid(33174);
        s.setSname("Lokesh");
        s.setBranch("CSE");
        s.setSmarks(35);

        Configuration config = new Configuration();
        config.configure(); // loads 
        config.addAnnotatedClass(Student.class);

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(s);
        transaction.commit();

        session.close();
        factory.close();
    }
}
