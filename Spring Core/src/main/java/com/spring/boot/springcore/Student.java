package com.spring.boot.springcore;

public class Student {
    private String name;
    private int age;


    public String getName() {
        return name;
    }

    //   XML injection
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void display(){
        System.out.println("Student name:"+name +" age:"+age);
    }

}
