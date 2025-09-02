package com.spring.boot.springcore;

public class Course {
    private String courseName;

    public Course(String  courseName){
        this.courseName=courseName;
    }

    public void display(){
        System.out.println("Course Name:"+courseName);
    }
}
