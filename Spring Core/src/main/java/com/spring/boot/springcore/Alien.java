package com.spring.boot.springcore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component  // spring responsibility to manage this object
public class Alien {
    private int age;

    @Autowired
    Laptop laptop;

    public Alien() {

    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public  void code(){
//        System.out.println("learning spring boot");
        laptop.coding();
    }


}
