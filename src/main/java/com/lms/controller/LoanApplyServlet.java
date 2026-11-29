package com.lms.controller;

import com.lms.dao.LoanDAO;
import com.lms.model.LoanApplication;
import com.lms.model.User;
import com.lms.model.Eligibility;
import com.lms.service.LoanEligibilityService;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoanApplyServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/jsp/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        try {
            String loanType = req.getParameter("loanType");
            double amount = Double.parseDouble(req.getParameter("amount"));
            int tenure = Integer.parseInt(req.getParameter("tenure"));

            if (loanType == null || loanType.trim().isEmpty() || amount <= 0 || tenure <= 0) {
                res.sendRedirect("jsp/applyLoan.jsp?error=invalid");
                return;
            }

            // Eligibility check
            Eligibility eligibility = LoanEligibilityService.checkEligibility(
                    user.getUserId(),
                    user.getAge(),
                    user.getSalary(),
                    user.getCreditScore()
            );

            if (eligibility == null || !eligibility.isEligible()) {
                res.sendRedirect("jsp/applyLoan.jsp?error=notEligible");
                return;
            }

            double maxLoan = LoanEligibilityService.calculateMaxLoan(
                    user.getSalary(),
                    user.getCreditScore()
            );

            double existingLoan = LoanDAO.getTotalLoanByUser(user.getUserId());

            if (existingLoan + amount > maxLoan) {
                res.sendRedirect("jsp/applyLoan.jsp?error=limitExceeded");
                return;
            }

            // Create loan object
            LoanApplication loan = new LoanApplication();
            loan.setUserId(user.getUserId());
            loan.setLoanType(loanType);
            loan.setLoanAmount(amount);
            loan.setTenure(tenure);
            loan.setStatus("PENDING");

            boolean success = LoanDAO.applyLoan(loan);

            if (success) {
                session.setAttribute("msg", "Loan application submitted successfully");
                res.sendRedirect(req.getContextPath() + "/jsp/userDashboard.jsp");
            } else {
                res.sendRedirect(req.getContextPath() + "/jsp/applyLoan.jsp?error=server");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect(req.getContextPath() + "/jsp/applyLoan.jsp?error=server");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.sendRedirect(req.getContextPath() + "/jsp/applyLoan.jsp");
    }
}