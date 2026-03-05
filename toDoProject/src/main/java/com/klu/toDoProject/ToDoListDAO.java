package com.klu.toDoProject;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.toDoProject.HibernateUtil;

public class ToDoListDAO {
	public void saveStudent(TodoList s) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(s);
            tx.commit();
        }
    }
    public TodoList getStudent(int id) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.get(TodoList.class, id);
        }
    }
    public List<TodoList> getAllStudents() {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.createQuery("from todolist", TodoList.class).list();
        }
    }
    public void updateStudent(TodoList s) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(s);
            tx.commit();
        }
    }
    public boolean deleteStudent(int id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getFactory().openSession()) {
            TodoList s = session.get(TodoList.class, id);

            if (s == null)
            {
                return false;     
            }

            tx = session.beginTransaction();
            session.delete(s);
            tx.commit();

            return true;        

        } 
        catch (Exception e) 
        {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }
}
