package com.klu.toDoProject;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.*;
import java.util.*;

public class App {
    public static void main(String[] args) {
        Configuration config = new Configuration();
        config.addAnnotatedClass(TodoList.class);
        config.configure();
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        String task;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Task: ");
        task = sc.nextLine();
        TodoList tasked = new TodoList();
        tasked.setTask(task);
        session.persist(tasked);
        tx.commit();
        sc.close();
    }
}
