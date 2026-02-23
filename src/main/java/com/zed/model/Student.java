package com.zed.model;

public class Student {
    public String fullname;
    public int age;
    public String course;

    public Student(String fullname, int age, String course) {
        this.fullname = fullname;
        this.age = age;
        this.course = course;
    }

    public void greet() {
        System.out.println("Hello my name is " + fullname);
    }
}
