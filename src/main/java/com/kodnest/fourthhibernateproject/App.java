package com.kodnest.fourthhibernateproject;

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
    	Scanner scan = new Scanner(System.in);
       SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
       Session session = factory.openSession();
       Transaction transaction = session.beginTransaction();
       System.out.println("enter id of a student to update name and emailto update");
       int id = scan.nextInt();
       Student obj = session.get(Student.class, id);
       if (obj != null) {
    	   System.out.println("enter new name and new email");
    	   String name = scan.next();
    	   String email = scan.next();
           obj.setName(name);
           obj.setEmail(email);
           session.persist(obj);
           System.out.println("updated successful");
    	   }
       else {
    	   System.out.println("Student with id"+id+" not found to update");
    	   transaction.commit();
    	   session.close();
    	   factory.close();
    	   scan.close();
       }
       
       
    }
}