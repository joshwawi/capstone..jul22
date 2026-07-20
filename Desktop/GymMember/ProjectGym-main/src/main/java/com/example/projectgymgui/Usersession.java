package com.example.projectgymgui;

import java.io.Serializable;

// Implements Serializable so Java can save this object to a file
public class Usersession implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String role;

    public Usersession(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}