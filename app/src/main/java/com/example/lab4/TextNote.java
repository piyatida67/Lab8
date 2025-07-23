package com.example.lab4;

import com.google.gson.annotations.SerializedName;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Represents a text-based note, inheriting from the abstract Note class.
 */
public class TextNote extends Note {

    @SerializedName("body")
    private String textContent;


    //private String textContent;

    public TextNote(String title, String textContent, User user) {
        super(title, new Date(), user);
        this.textContent = textContent;
    }

    public TextNote(String title, Date createdDate, String textContent, User user) {
        super(title, createdDate, user);
        this.textContent = textContent;
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String content) {
        this.textContent = content;
    }

    @Override
    public String display() {
        String userInfo = "";
        if (user != null) {
            userInfo = "User: " + user.getUser() + " (ID: " + user.getStudentId() + ", Email: " + user.getEmail() + ")\n";
        }
        // Format the Date object for display
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String formattedDate = dateFormat.format(createdDate);

        return userInfo
                + "Title: " + title + "\n"
                + "Content: " + textContent + "\n"
                + "Created Date: " + formattedDate;
    }
}
