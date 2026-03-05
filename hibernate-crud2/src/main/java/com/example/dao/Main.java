package com.example.dao;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        Student s = new Student();
//        s.setSid(33174);
//        s.setSname("Lokesh");
//        s.setBranch("CSE");
//        s.setSmarks(35);

        Configuration config = new Configuration();
        config.configure();             
        config.addAnnotatedClass(Student.class);

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();
//        session.persist(s);
//        transaction.commit();
        Student s1 = session.get(Student.class, 33174);
        session.delete(s1);
//        s1.setSmarks(100);
//        session.update(s1);
        transaction.commit();
//        System.out.println(s1);
//        System.out.println(s1.getSid());
//        System.out.println(s1.getSname());
//        System.out.println(s1.getBranch());
//        System.out.println(s1.getSmarks());

        session.close();
        factory.close();
    }
}
