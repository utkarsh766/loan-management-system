package com.lms.service;

import com.lms.model.Eligibility;

public class LoanEligibilityService {

	public static Eligibility checkEligibility(int userId, int age, double salary, int creditScore) {
	    Eligibility eligibility = new Eligibility();
	    eligibility.setUserId(userId);
	    eligibility.setAge(age);
	    eligibility.setSalary(salary);
	    eligibility.setCreditScore(creditScore);

	    eligibility.setEligible(true);
	    String reason = "Eligible for loan";

	    if (age < 21 || age > 60) {
	        eligibility.setEligible(false);
	        reason = "Age must be between 21 and 60 (provided age: " + age + ")";
	    } else if (salary < 25000) {
	        eligibility.setEligible(false);
	        reason = "Salary must be at least 25,000 (provided salary: " + salary + ")";
	    } else if (creditScore < 650) {
	        eligibility.setEligible(false);
	        reason = "Credit score must be at least 650 (provided score: " + creditScore + ")";
	    }

	    eligibility.setReason(reason);
	    return eligibility;
	}

    public static double calculateMaxLoan(double salary) {
        return salary * 20;
    }
    public static double calculateMaxLoan(double salary, int creditScore) {
        double factor = 20;

        if (creditScore >= 750) factor = 25;
        else if (creditScore >= 700) factor = 20;
        else if (creditScore >= 650) factor = 15;
        else factor = 10;

        return salary * factor;
    }
}