// User.java
package com.example.lab4;

public class User {
    private String user;
    private String studentId;
    private String email;

    public User(String user, String studentId, String email) {
        this.user = user;
        this.studentId = studentId;
        this.email = email;
    }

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