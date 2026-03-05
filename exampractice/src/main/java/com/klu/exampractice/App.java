package com.klu.exampractice;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App 
{
    @SuppressWarnings("unchecked")
	public static void main( String[] args )
    {
        Configuration config = new Configuration();
        config.addAnnotatedClass(StudentList.class);
        config.configure();
        SessionFactory factory = config.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction tx = session.beginTransaction();
        
        Scanner sc = new Scanner(System.in);
//        StudentList s1 = new StudentList();
//        System.out.print("Enter your name: ");
//        s1.setName(sc.next());
//        System.out.print("Enter your marks: ");
//        s1.setMarks(sc.nextInt());
//        System.out.print("Enter your department: ");
//        s1.setDepartment(sc.next()); 
//        System.out.print("Enter your id: ");
//        int id = sc.nextInt();
//        StudentList s2 = session.get(StudentList.class, id);
//        if(s2!=null)
//        {
//        	session.delete(s2);
//        }
//        System.out.println(s2);
//        System.out.println("Enter a Student Department Name: ");
//        s2.setDepartment(sc.next());
//        session.update(s2);
        Query<StudentList> q = session.createQuery("from StudentList",StudentList.class);
        List<StudentList> sl = q.list(); 
        for(StudentList s:sl)
        {
        	System.out.println(s);
        }
        System.out.println("---------------------------------------------");
        Query<StudentList> q1 = session.createQuery("from StudentList where marks<:a");
        q1.setParameter("a", 50);
        List<StudentList> sl1 = q1.list();
        for(StudentList s:sl1)
        {
        	System.out.println(s);
        }
        System.out.println("---------------------------------------------");
        Query<StudentList> q3 = session.createQuery("from StudentList order by name asc");
        List<StudentList> sl2 = q3.list();
        for(StudentList s:sl2)
        {
        	System.out.println(s);
        }
        System.out.println("-------------------------------------------");
        Query q4 = session.createQuery("Select AVG(marks) from StudentList");
        double l1 = (double)q4.uniqueResult();
        System.out.println(l1);
        tx.commit();
        sc.close();
    }
}
