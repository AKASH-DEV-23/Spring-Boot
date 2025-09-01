package com.spring.boot.hibernate.main;

import com.spring.boot.hibernate.entity.Alien;
import com.spring.boot.hibernate.entity.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestManyToMany {
    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        Alien a1=new Alien();
        a1.setName("AKASH");

        Alien a2=new Alien();
        a2.setName("Vikash");

        Course c1=new Course();
        c1.setTitle("Java");

        Course c2=new Course();
        c2.setTitle("Hibernate");

        a1.getCourses().add(c1);
        a1.getCourses().add(c2);

        a2.getCourses().add(c1);

        c1.getAliens().add(a1);
        c1.getAliens().add(a2);
        c2.getAliens().add(a1);

        session.persist(a1);
        session.persist(a2);

        transaction.commit();
        session.close();
    }
}
