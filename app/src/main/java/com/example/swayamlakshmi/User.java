package com.example.swayamlakshmi;

public class User {
    private String uid;
    private String name;
    private String phone;
    private String role; // "admin" or "member"
    private String shgId;
    private String language;

    public User() {}

    public User(String uid, String name, String phone, String role, String shgId, String language) {
        this.uid = uid;
        this.name = name;
        this.phone = phone;
        this.role = role;
        this.shgId = shgId;
        this.language = language;
    }

    // Getters and Setters
    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getShgId() { return shgId; }
    public void setShgId(String shgId) { this.shgId = shgId; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
}
