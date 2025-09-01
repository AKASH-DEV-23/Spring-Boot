package com.spring.boot.hibernate.main;

import com.spring.boot.hibernate.entity.Passport;
import com.spring.boot.hibernate.entity.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestOneToOne {
    public static void main(String[] args){
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Passport passport= new Passport();
        passport.setPassportNumber("P12345");

        Person person = new Person();
        person.setName("AKASH");
        person.setPassport(passport);

        session.persist(person);

        transaction.commit();
        session.close();
    }
}
