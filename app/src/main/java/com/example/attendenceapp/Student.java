package com.example.attendenceapp;

public class Student {
    private String name;
    private String rollNumber;
    private String className;

    public Student(String name, String rollNumber, String className) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.className = className;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getClassName() {
        return className;
    }
}
