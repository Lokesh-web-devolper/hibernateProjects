package com.example.hibernate_crudOperations;
import java.util.*;

import org.hibernate.Transaction;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
public class Main
{
	public static void main(String[] args)
	{
		Configuration config = new Configuration();
		config.addAnnotatedClass(Student.class);
		config.configure();
		SessionFactory factory = config.buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = null;
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			System.out.println("1. INSERT DATA");
			System.out.println("2. UPDATE DATA");
			System.out.println("3. DELETE DATA");
			System.out.println("4. READ DATA");
			System.out.println("5. EXIT");
			System.out.println("-----------------------");
			System.out.println("CHOOSE ONE ABOVE OPTION");
			int n = sc.nextInt();
			switch(n)
			{
			case 1: transaction = session.beginTransaction();
					System.out.print("ENTER A STUDENT ID NUMBER : ");
					int id = sc.nextInt();
					sc.nextLine();
					System.out.print("ENTER A STUDENT NAME : ");
					String name = sc.nextLine();
					System.out.print("ENTER A STUDENT BRANCH : ");
					String branch = sc.next();
					System.out.print("ENTER A STUDENT MOBILE NUMBER : ");
					double number = sc.nextDouble();
					System.out.print("ENTER A STUDENT MARKS : ");
					int marks = sc.nextInt();
					session.persist(new Student(id,name,branch,number,marks));
					transaction.commit();
					System.out.println(("Data insert successfully").toUpperCase());
					break;
			case 2: transaction = session.beginTransaction();
					System.out.print("ENTER STUDENT ID NUMBER TO UPDATE: ");
					int id1 = sc.nextInt();
					sc.nextLine();
					Student s = session.get(Student.class, id1);
					if(s!=null)
					{
						System.out.print("ENTER STUDENT NAME TO UPDATE : ");
						 s.setSname(sc.nextLine());
						System.out.print("ENTER STUDENT BRANCH TO UPDATE : ");
						s.setBranch(sc.next());
						System.out.print("ENTER STUDENT MOBILE NUMBER TO UPDATE : ");
						s.setMobile_Number(sc.nextDouble());
						System.out.print("ENTER STUDENT MARKS TO UPDATE : ");
						s.setMarks(sc.nextInt());
						session.update(s);
						transaction.commit();
						System.out.println("DATA UPDATED SUCCESSFULLY");
					}
					else
					{
						System.out.print("YOU ENTERD ID NOT IN THE RECORDS");
					}
					break;
			case 3: transaction = session.beginTransaction();
					System.out.println("ENTER ID NUMBER WHICH RECORD TO DELETE");
			        int did = sc.nextInt();
			        Student ds = session.get(Student.class, did);
			        if(ds!=null)
			        {
			        	System.out.println(ds);
			        	session.delete(ds);
			        	transaction.commit();
			        	System.out.println("DELETED SUCCESSFULLY");
			        }
			        else
			        {
			        	System.out.println("YOUR ID NUMBER NOT IN THE RECORDS");
			        }
			        break;
			case 4: System.out.print("ENTER  ID NUMBER : ");
					int rid = sc.nextInt();
					Student s2 = session.get(Student.class, rid);
					if(s2!=null)
					{
						System.out.println(s2);
					}
					else
					{
						System.out.println("THE ID NUMBER NOT IN THE DATABASE");
					}
					break;
			case 5: System.out.println(("Thanks for giving the data").toUpperCase());
					break;
			default : System.out.println("Choose the correct option");
			}
			if(n==5)
			{
				break;
			}
		}
		sc.close();
	}
}