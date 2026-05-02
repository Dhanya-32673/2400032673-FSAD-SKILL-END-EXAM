package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.addAnnotatedClass(Course.class).buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        Session session1 = factory.openSession();
        Transaction tx1 = session1.beginTransaction();

        Course c1 = new Course();
        c1.setName("Java Programming");
        c1.setDescription("Core Java Course");
        c1.setDate(new Date());
        c1.setStatus("Active");
        session1.persist(c1);

        Course c2 = new Course();
        c2.setName("Python Programming");
        c2.setDescription("Python Basics");
        c2.setDate(new Date());
        c2.setStatus("Active");
        session1.persist(c2);

        Course c3 = new Course();
        c3.setName("Web Development");
        c3.setDescription("HTML CSS JS");
        c3.setDate(new Date());
        c3.setStatus("Active");
        session1.persist(c3);

        tx1.commit();
        session1.close();

        System.out.println("3 Records Inserted Successfully!");
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        Course course = session2.get(Course.class, id);

        if (course != null) {
            System.out.println("ID: " + course.getId());
            System.out.println("Name: " + course.getName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Date: " + course.getDate());
            System.out.println("Status: " + course.getStatus());
        } else {
            System.out.println("Course Not Found");
        }

        tx2.commit();
        session2.close();

        factory.close();
        sc.close();
    }
}