package com.spring.boot.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext applicationcontext= new ClassPathXmlApplicationContext("spring.xml");

        Alien obj1=(Alien)applicationcontext.getBean("alien1");
        obj1.setAge(10);
//        obj1.code();
        System.out.println(obj1.getAge());

        Alien obj2=(Alien)applicationcontext.getBean("alien1");
        System.out.println(obj2.getAge());

    }
}
