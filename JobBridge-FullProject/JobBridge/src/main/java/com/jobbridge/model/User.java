package com.jobbridge.model;

import java.sql.Timestamp;

/**
 * User.java - Model class for users table
 */
public class User {

    private int       userId;
    private String    fullName;
    private String    email;
    private String    password;
    private String    phone;
    private String    role;       // candidate | recruiter | admin
    private String    location;
    private Timestamp createdAt;

    public User() {}

    public User(String fullName, String email, String password, String phone, String role, String location) {
        this.fullName = fullName;
        this.email    = email;
        this.password = password;
        this.phone    = phone;
        this.role     = role;
        this.location = location;
    }

    // Getters and Setters
    public int       getUserId()              { return userId; }
    public void      setUserId(int id)        { this.userId = id; }
    public String    getFullName()            { return fullName; }
    public void      setFullName(String n)    { this.fullName = n; }
    public String    getEmail()               { return email; }
    public void      setEmail(String e)       { this.email = e; }
    public String    getPassword()            { return password; }
    public void      setPassword(String p)    { this.password = p; }
    public String    getPhone()               { return phone; }
    public void      setPhone(String p)       { this.phone = p; }
    public String    getRole()                { return role; }
    public void      setRole(String r)        { this.role = r; }
    public String    getLocation()            { return location; }
    public void      setLocation(String l)    { this.location = l; }
    public Timestamp getCreatedAt()           { return createdAt; }
    public void      setCreatedAt(Timestamp t){ this.createdAt = t; }
}
