package com.example.lab3;

public abstract class Note {
    protected String title;
    protected String createdDate;
    protected User user; // เพิ่มตัวแปรสำหรับเก็บข้อมูล User

    public Note(String title, String createdDate, User user){
        this.title = title;
        this.createdDate = createdDate;
        this.user = user;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public abstract String display();
}