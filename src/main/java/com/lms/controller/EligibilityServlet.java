package com.lms.controller;

import com.lms.dao.EligibilityDAO;
import com.lms.model.Eligibility;
import com.lms.service.LoanEligibilityService;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class EligibilityServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/jsp/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        try {
            // Fetch existing eligibility details from DB (age, salary, creditScore)
            Eligibility eligibility = EligibilityDAO.getEligibility(userId);

            if (eligibility == null) {
                res.sendRedirect(req.getContextPath() + "/error.jsp");
                return;
            }

            // Call service with 4 parameters (userId included)
            Eligibility result = LoanEligibilityService.checkEligibility(
                    userId,
                    eligibility.getAge(),
                    eligibility.getSalary(),
                    eligibility.getCreditScore()
            );

            // Set the eligibility object for JSP
            req.setAttribute("eligibility", result);

            RequestDispatcher rd = req.getRequestDispatcher("/jsp/eligibilityResult.jsp");
            rd.forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect(req.getContextPath() + "/error.jsp");
        }
    }
}