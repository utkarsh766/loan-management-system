package com.lms.model;

public class Eligibility {

    private int userId;
    private boolean isEligible;
    private String reason;

    // Financial fields
    private int age;
    private double salary;
    private int creditScore;

    public Eligibility() {}

    public Eligibility(int userId, boolean isEligible, String reason, int age, double salary, int creditScore) {
        this.userId = userId;
        this.isEligible = isEligible;
        this.reason = reason;
        this.age = age;
        this.salary = salary;
        this.creditScore = creditScore;
    }

    // Getters & Setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public boolean isEligible() { return isEligible; }
    public void setEligible(boolean eligible) { isEligible = eligible; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public int getCreditScore() { return creditScore; }
    public void setCreditScore(int creditScore) { this.creditScore = creditScore; }

    @Override
    public String toString() {
        return "Eligibility{" +
                "userId=" + userId +
                ", isEligible=" + isEligible +
                ", reason='" + reason + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", creditScore=" + creditScore +
                '}';
    }
}