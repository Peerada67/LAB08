package com.example.lab05;

import com.google.gson.annotations.SerializedName;

public class TextNote extends Note {

    @SerializedName("body")
    private String TextContent;
    //private String TextContent;

    public TextNote(String title, String createdDate, User user) {
        super(title, createdDate, user);
    }

    public String getTextContent() {
        return TextContent;
    }

    public void setTextContent(String content) {
        this.TextContent = content;
    }

    @Override
    public String display() {
        return "User: " + user.getUser() + " (ID: " + user.getStudentId() + ")\n"
                + "Title: " + title + "\n"
                + "Content: " + TextContent + "\n"
                + "Created Date: " + createdDate;
    }
}