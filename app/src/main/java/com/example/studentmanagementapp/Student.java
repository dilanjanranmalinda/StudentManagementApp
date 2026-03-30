package com.example.studentmanagementapp;

public class Student {


    String id;
    String name;
    String course;
    String phone;

    public Student(){}

    public Student(String id, String name, String course, String phone){
        this.id = id;
        this.name = name;
        this.course = course;
        this.phone = phone;
    }

    public String getId() { return id; }

    public String getName() { return name; }

    public String getCourse() { return course; }

    public String getPhone() { return phone; }
}
