package com.spring.boot.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStudent {

    public static void main(String[] args) {
        ApplicationContext applicationcontext=new ClassPathXmlApplicationContext("spring.xml");

        Student obj= (Student)applicationcontext.getBean("student1");
        obj.display();

        Student obj1=(Student)applicationcontext.getBean("student2");
        obj1.display();

        Course course=(Course) applicationcontext.getBean("course");
        course.display();
    }
}
