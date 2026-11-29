package com.lms.model;

public class LoanApplication {

    private int applicationId;
    private int loanId;
    private int userId;
    private String loanType;
    private Double loanAmount;       // Changed to Double for null-safety
    private int tenure;
    private String status;
         // Changed to Double
    private int creditScore;         // Added for admin display
    private String userName;         // Optional for display
    private String userEmail;        // Optional for display

    // ===== Getters and Setters =====
    public int getApplicationId() { return applicationId; }
    public void setApplicationId(int applicationId) { this.applicationId = applicationId; }

    public int getLoanId() { return loanId; }
    public void setLoanId(int loanId) { this.loanId = loanId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getLoanType() { return loanType; }
    public void setLoanType(String loanType) { this.loanType = loanType; }

    public Double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(Double loanAmount) { this.loanAmount = loanAmount; }

    public int getTenure() { return tenure; }
    public void setTenure(int tenure) { this.tenure = tenure; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getCreditScore() { return creditScore; }
    public void setCreditScore(int creditScore) { this.creditScore = creditScore; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
}