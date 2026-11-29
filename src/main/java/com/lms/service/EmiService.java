package com.lms.service;

import com.lms.dao.PaymentDAO;
import com.lms.model.EmiPayment;
import java.util.List;

public class EmiService {

    // Pay EMI (NO amount from user)
    public boolean payEmi(int accountId) {
        return PaymentDAO.payEmi(accountId);
    }

    // Get payment history
    public List<EmiPayment> getPaymentHistory(int userId) {
        return PaymentDAO.getPaymentHistory(userId);
    }
}