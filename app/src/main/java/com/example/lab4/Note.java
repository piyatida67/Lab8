package com.example.lab4;

import java.util.Date;

/**
 * The abstract base class for all note types.
 * It now uses a java.util.Date object for the creation date for better consistency.
 */
public abstract class Note {
    protected String title;
    protected Date createdDate;
    protected User user;

    public Note(String title, Date createdDate, User user) {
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

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public abstract String display();
}
