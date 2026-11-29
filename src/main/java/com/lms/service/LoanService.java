package com.lms.service;

import com.lms.dao.LoanDAO;
import com.lms.model.LoanApplication;
import com.lms.model.LoanType;
import com.lms.model.Eligibility;

import java.util.List;

public class LoanService {

    // Apply for a new loan
    public boolean applyLoan(int userId, LoanType type, double amount, int tenure) {
        LoanApplication loan = new LoanApplication();
        loan.setUserId(userId);
        loan.setLoanType(type.name());
        loan.setLoanAmount(amount);
        loan.setTenure(tenure);
        loan.setStatus("PENDING");
        return LoanDAO.applyLoan(loan); // ✅ Correct DAO method
    }

    // Check eligibility
    public Eligibility checkEligibility(int age, double salary, int creditScore) {
        Eligibility e = new Eligibility();
        e.setAge(age);
        e.setSalary(salary);
        e.setCreditScore(creditScore);
        e.setEligible(true); // default eligible

        // Age rule
        if (age < 21 || age > 60) {
            e.setEligible(false);
            e.setReason("Age not eligible");
        }
        // Salary rule
        else if (salary < 15000) {
            e.setEligible(false);
            e.setReason("Salary too low");
        }
        // Credit score rule
        else if (creditScore < 600) {
            e.setEligible(false);
            e.setReason("Credit score too low");
        }

        return e;
    }

    // Get all pending loan applications
    public List<LoanApplication> getPendingLoans() {
        return LoanDAO.getPendingLoans();
    }

    // Approve a loan
    public boolean approveLoan(int applicationId) {
        return LoanDAO.updateLoanStatus(applicationId, "APPROVED");
    }

    // Reject a loan
    public boolean rejectLoan(int applicationId) {
        return LoanDAO.updateLoanStatus(applicationId, "REJECTED");
    }
}