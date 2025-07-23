package com.example.lab4;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Represents a checklist-based note, inheriting from the abstract Note class.
 */
public class CheckListNote extends Note {
    private List<String> items;

    public CheckListNote(String title, List<String> items, User user) {
        super(title, new Date(), user);
        this.items = items;
    }

    public CheckListNote(String title, Date createdDate, List<String> items, User user) {
        super(title, createdDate, user);
        this.items = items;
    }

    public List<String> getItems() {
        return items;
    }

    public void setItems(List<String> items) {
        this.items = items;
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

        StringBuilder itemsList = new StringBuilder();
        if (items != null) {
            for (String item : items) {
                itemsList.append("- ").append(item).append("\n");
            }
        }

        return userInfo
                + "Title: " + title + "\n"
                + "Checklist Items:\n" + itemsList.toString()
                + "Created Date: " + formattedDate;
    }
}
