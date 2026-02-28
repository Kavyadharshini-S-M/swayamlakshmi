package com.example.swayamlakshmi;

public class Loan {
    private String loanId;
    private String memberId;
    private String shgId;
    private double principal;
    private double interestRate;
    private int tenureMonths;
    private double emi;
    private String status; // "Pending", "Active", "Closed", "Overdue"
    private long appliedDate;

    public Loan() {}

    public Loan(String loanId, String memberId, String shgId, double principal, double interestRate, int tenureMonths, double emi, String status, long appliedDate) {
        this.loanId = loanId;
        this.memberId = memberId;
        this.shgId = shgId;
        this.principal = principal;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;
        this.emi = emi;
        this.status = status;
        this.appliedDate = appliedDate;
    }

    // Getters and Setters
    public String getLoanId() { return loanId; }
    public String getMemberId() { return memberId; }
    public String getShgId() { return shgId; }
    public double getPrincipal() { return principal; }
    public double getInterestRate() { return interestRate; }
    public int getTenureMonths() { return tenureMonths; }
    public double getEmi() { return emi; }
    public String getStatus() { return status; }
    public long getAppliedDate() { return appliedDate; }
}
