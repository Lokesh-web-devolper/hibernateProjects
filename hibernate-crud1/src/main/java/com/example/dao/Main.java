package com.example.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Alien a1 = new Alien();
		a1.setAid(101);
		a1.setAname("Lokesh");
		a1.setTech("Java");
		Configuration config = new Configuration();
		config.addAnnotatedClass(com.example.dao.Alien.class);
		config.configure();
		SessionFactory factory = config.buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		session.persist(a1);
		transaction.commit();
	}

}
