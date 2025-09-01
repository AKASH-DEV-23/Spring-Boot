package com.spring.boot.hibernate.main;

import com.spring.boot.hibernate.entity.Department;
import com.spring.boot.hibernate.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestOneToMany {
    public static void main(String[] args){
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        Department department = new Department();
        department.setName("CSE");

        Employee employee1= new Employee();
        employee1.setName("AKASH");
        employee1.setDepartment(department);

        Employee employee2= new Employee();
        employee2.setName("Vikash");
        employee2.setDepartment(department);

        department.getEmployees().add(employee1);
        department.getEmployees().add(employee2);

        session.persist(department);
        transaction.commit();
        session.close();
    }
}
