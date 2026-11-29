package com.lms.model;

public enum LoanType {
    HOME_LOAN("Home Loan"),
    PERSONAL_LOAN("Personal Loan"),
    CAR_LOAN("Car Loan"),
    EDUCATION_LOAN("Education Loan");

    private final String displayName;

    LoanType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}