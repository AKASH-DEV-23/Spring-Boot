package com.spring.boot.hibernate.main;

import com.spring.boot.hibernate.entity.Student;
import com.spring.boot.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class TestStudent {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Session session = sessionFactory.openSession();
        System.out.println("Session Opened");
        Transaction transaction=session.beginTransaction();

        Student student=new Student();
        student.setName("AKASH");
        student.setEmail("ak@gmail.com");

        session.persist(student);

        transaction.commit();
        session.close();
        System.out.println("Student Saved");
    }
}
