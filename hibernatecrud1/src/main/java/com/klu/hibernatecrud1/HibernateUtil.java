package com.klu.hibernatecrud1;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
public class HibernateUtil {
    private static SessionFactory factory;
    static {
    	Configuration config = new Configuration();
    	config.configure();
    	factory = config.buildSessionFactory();
    }
    public static SessionFactory getFactory() {
        return factory;
    }
}