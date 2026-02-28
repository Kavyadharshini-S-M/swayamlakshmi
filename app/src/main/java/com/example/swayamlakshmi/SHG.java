package com.example.swayamlakshmi;

import java.util.Map;

public class SHG {
    private String shgId;
    private String name;
    private String village;
    private long createdDate;
    private double totalSavings;
    private double totalLoans;
    private int membersCount;
    private String meetingStatus;

    public SHG() {}

    public SHG(String shgId, String name, String village, long createdDate, double totalSavings, double totalLoans, int membersCount, String meetingStatus) {
        this.shgId = shgId;
        this.name = name;
        this.village = village;
        this.createdDate = createdDate;
        this.totalSavings = totalSavings;
        this.totalLoans = totalLoans;
        this.membersCount = membersCount;
        this.meetingStatus = meetingStatus;
    }

    // Getters and Setters
    public String getShgId() { return shgId; }
    public void setShgId(String shgId) { this.shgId = shgId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public long getCreatedDate() { return createdDate; }
    public void setCreatedDate(long createdDate) { this.createdDate = createdDate; }
    public double getTotalSavings() { return totalSavings; }
    public void setTotalSavings(double totalSavings) { this.totalSavings = totalSavings; }
    public double getTotalLoans() { return totalLoans; }
    public void setTotalLoans(double totalLoans) { this.totalLoans = totalLoans; }
    public int getMembersCount() { return membersCount; }
    public void setMembersCount(int membersCount) { this.membersCount = membersCount; }
    public String getMeetingStatus() { return meetingStatus; }
    public void setMeetingStatus(String meetingStatus) { this.meetingStatus = meetingStatus; }
}
