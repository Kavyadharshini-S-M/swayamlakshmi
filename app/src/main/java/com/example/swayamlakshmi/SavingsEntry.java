package com.example.swayamlakshmi;

public class SavingsEntry {
    private String entryId;
    private String memberId;
    private double amount;
    private long date;
    private String enteredBy;

    public SavingsEntry() {}

    public SavingsEntry(String entryId, String memberId, double amount, long date, String enteredBy) {
        this.entryId = entryId;
        this.memberId = memberId;
        this.amount = amount;
        this.date = date;
        this.enteredBy = enteredBy;
    }

    public String getEntryId() { return entryId; }
    public String getMemberId() { return memberId; }
    public double getAmount() { return amount; }
    public long getDate() { return date; }
    public String getEnteredBy() { return enteredBy; }
}
