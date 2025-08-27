package com.example.lab05;

import java.util.List;

public class CheckListNote extends Note {
    private List<String> items;

    // Constructor ที่เรียกใช้ super(title, createdDate, user)
    public CheckListNote(String title, String createdDate, List<String> items, User user) {
        super(title, createdDate, user);
        this.items = items;
    }

    // Constructor เดิมสำหรับกรณีที่ไม่มี User
    public CheckListNote(String title, String createdDate, List<String> items) {
        super(title, createdDate);
        this.items = items;
    }

    // เพิ่มเมท็อด getItems() เพื่อให้ NoteMapper เรียกใช้งานได้
    public List<String> getItems() {
        return items;
    }

    @Override
    public String display() {
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append("User: ").append(user.getUser()).append(" (ID: ").append(user.getStudentId()).append(")\n");
        }
        sb.append("Title: ").append(title).append(" (").append(createdDate).append(")\n");
        for (String item : items) {
            sb.append("- ").append(item).append("\n");
        }
        return sb.toString();
    }
}