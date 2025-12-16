package com.kodnest.firstHibernateProject;
import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
/**
 * Hello world!
 */
public class App {
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name marks and mail");
        Student s1=new Student(sc.next(),sc.nextInt(),sc.next());
        
        //hibernate 7 steps
        //step1: load configuration
        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");
        
        //step2: create session factory
        SessionFactory factory=config.buildSessionFactory();
        
        //step3: open session
        Session session = factory.openSession();
        
        //step4: Begin Transaction
        Transaction transaction=session.beginTransaction();
        
        //step5: perform operation
        session.persist(s1);
        
        //step6: commit Transaction
        transaction.commit();
       
        //step7: close session and sessionFactory
        session.close();
        factory.close();
    }
}
