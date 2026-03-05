package com.klu.hibernatecrud1;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class StudentDAO {
    public void saveStudent(Student s) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(s);
            tx.commit();
        }
    }
    public Student getStudent(int id) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.get(Student.class, id);
        }
    }
    public List<Student> getAllStudents() {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.createQuery("from Student", Student.class).list();
        }
    }
    public void updateStudent(Student s) {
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
            Student s = session.get(Student.class, id);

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
    public Long countStudent()
    {
    	Session session = HibernateUtil.getFactory().openSession();
    	Query q = session.createQuery("select count(id) from Student");
    	return (Long)q.uniqueResult();
    }
    public List<Student> detailsByName(String name)
    {
    	Session session = HibernateUtil.getFactory().openSession();
    	Query q = session.createQuery("from Student where name=:d");
    	q.setParameter("d", name);
    	return q.list();
    }
}