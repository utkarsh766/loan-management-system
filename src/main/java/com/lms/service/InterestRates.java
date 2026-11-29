package com.lms.service;

/**
 * Annual interest rate (in %) used when a loan is approved.
 * These are example rates for this academic project; change them here in one place.
 */
public final class InterestRates {

    public static final double DEFAULT_RATE = 10.0;

    private InterestRates() {
    }

    public static double forLoanType(String loanType) {
        if (loanType == null) {
            return DEFAULT_RATE;
        }
        switch (loanType.trim().toLowerCase()) {
            case "home loan":
                return 8.5;
            case "car loan":
                return 9.5;
            case "education loan":
                return 9.0;
            case "personal loan":
                return 12.0;
            default:
                return DEFAULT_RATE;
        }
    }
}
