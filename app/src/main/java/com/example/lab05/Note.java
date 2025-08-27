package com.example.lab05;

public abstract class Note {
    protected String title;
    protected String createdDate;
    protected User user;

    public Note(String title, String createdDate) {
        this.title = title;
        this.createdDate = createdDate;
    }

    // เพิ่ม Constructor ใหม่นี้
    public Note(String title, String createdDate, User user) {
        this.title = title;
        this.createdDate = createdDate;
        this.user = user;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public abstract String display();
}