package com.example.lab3;

import com.google.gson.annotations.SerializedName;

public class TextNote extends Note {
    @SerializedName("body")
    private String textContent;
    //private String textContent;

    public TextNote(String title, String createdDate, User user) {
        super(title, createdDate, user); // แก้ไขให้รับ user
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String content) {
        if (!content.isEmpty()){
            this.textContent = content;
        }
    }

    @Override
    public String display() {
        return "User: " + user.getUser() + ", Student ID: " + user.getStudentId() + "\n" +
                "Title: " + title + "\n" +
                "Content: " + textContent + "\n" +
                "Date: " + createdDate;
    }
}