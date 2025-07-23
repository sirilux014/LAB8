package com.example.lab3;

import java.util.List;

public class CheckListNote extends Note {
    private List<String> items;

    public CheckListNote(String title, String createdDate, List<String> items, User user) {
        super(title, createdDate, user); // แก้ไขให้รับ user
        this.items = items;
    }

    // แก้ไข: เพิ่ม getter method สำหรับ items
    public List<String> getItems() {
        return items;
    }

    @Override
    public String display() {
        StringBuilder sb = new StringBuilder();
        sb.append("User: ").append(user.getUser()).append(", Student ID: ").append(user.getStudentId()).append("\n");
        sb.append("Title: ").append(title).append("\n");
        sb.append("CheckList: \n");
        for (String item : items) {
            sb.append("- ").append(item).append("\n");
        }
        sb.append("Date: ").append(createdDate);
        return sb.toString();
    }
}