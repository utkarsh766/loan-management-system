package com.lms.service;

public class EmiCalculatorService {

    public static double calculateEmi(double principal, double annualRate, int tenureMonths) {

        if (principal <= 0 || tenureMonths <= 0) return 0.0;

        if (annualRate <= 0) {
            return Math.round((principal / tenureMonths) * 100.0) / 100.0;
        }

        // Convert annual rate to monthly rate
        double monthlyRate = annualRate / (12 * 100);

        // EMI formula
        double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths))
                / (Math.pow(1 + monthlyRate, tenureMonths) - 1);

        // Round to 2 decimals
        return Math.round(emi * 100.0) / 100.0;
    }
}