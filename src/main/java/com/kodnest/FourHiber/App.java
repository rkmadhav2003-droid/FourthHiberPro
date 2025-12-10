package com.kodnest.FourHiber;

import java.util.Scanner;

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
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        
        System.out.println("Enter the id to be updated: ");
        int id = sc.nextInt();
        
        Student obj = session.get(Student.class, id);
        if(obj!=null) {
        	String name = sc.next();
        	String email = sc.next();
        	obj.setName(name);
        	obj.setEmail(email);
        	session.persist(obj);
        	System.out.println("Updated successfully!");
        }else {
        	System.out.println("Student do not exist!");
        }
        transaction.commit();
        
        session.close();
        factory.close();
        sc.close();
    }
}
