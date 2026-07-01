package com.example.attendenceapp;

public class Attendance {
    private String studentName;
    private String rollNumber;
    private String status;

    public Attendance(String studentName, String rollNumber, String status) {
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.status = status;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getStatus() {
        return status;
    }
}
