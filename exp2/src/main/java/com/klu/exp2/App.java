package com.klu.exp2;
import java.util.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(Bank.class);
        cfg.configure();
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        System.out.println("Get Customer Deatils By Name: ");
        Query q = session.createQuery("from Bank where accountHolderName = 'Lokesh'");
        List<Bank> ban = q.list();
        if(ban.isEmpty())
        {
        	System.out.println("There is no data your name");
        }
        for(Bank b:ban)
        {
        	System.out.println(b);
        }
//        System.out.println("-----------CUSTOMER DETAILS------------");
//        Query q = session.createQuery("from Bank");
//        List<Bank> ban = q.list();
//        for(Bank b:ban)
//        {
//        	System.out.println(b);
//        }
//        System.out.println("Enter Account Holder Name: ");
//        bank1.setAccountHolderName(sc.nextLine());
//        System.out.println("Enter Account Type(savings/current): ");
//        bank1.setAccountType(sc.next());
//        sc.nextLine();
//        System.out.println("Enter Branch Name: ");
//        bank1.setBranchName(sc.nextLine());
//        System.out.println("Enter IFSC code");
//        bank1.setIfscCode(sc.next());
//        System.out.println("Enter a Account Status(Active/Hold): ");
//        bank1.setAccountStatus(sc.next());
//        System.out.println("Enter a Current balance: ");
//        bank1.setAccountBalance(sc.nextDouble());
//        session.persist(bank1);
//        tx.commit();
//        session.close();
        sc.close();
    }
}
