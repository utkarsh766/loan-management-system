package com.lms.model;

public class Loan {
    private int loanId;
    private int userId;
    private double amount;
    private int tenure; // in months
    private String status;

    // Constructors
    public Loan() {}

    public Loan(int loanId, int userId, double amount, int tenure, String status) {
        this.loanId = loanId;
        this.userId = userId;
        this.amount = amount;
        this.tenure = tenure;
        this.status = status;
    }

    // Getters & Setters
    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getTenure() {
        return tenure;
    }

    public void setTenure(int tenure) {
        this.tenure = tenure;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}