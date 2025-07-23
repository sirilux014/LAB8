package com.example.lab3;

public class User {
    private String user;
    private String studentId;
    private String email;

    // Constructor ที่มีอยู่แล้ว
    public User(String user, String studentId, String email) {
        this.user = user;
        this.studentId = studentId;
        this.email = email;
    }

    // Default constructor ที่เพิ่มเข้ามา
    public User() {
    }

    // Getters สำหรับเรียกดูข้อมูล
    public String getUser() {
        return user;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getEmail() {
        return email;
    }
}