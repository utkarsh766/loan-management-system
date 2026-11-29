package com.lms.controller;

import com.lms.dao.PaymentDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class EmiPaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/jsp/login.jsp");
            return;
        }

        try {
            int accountId = Integer.parseInt(req.getParameter("accountId"));

            boolean paid = PaymentDAO.payEmi(accountId);

            if (paid) {
                res.sendRedirect(req.getContextPath() + "/jsp/paymentSuccess.jsp");
            } else {
                res.sendRedirect(req.getContextPath() + "/jsp/userDashboard.jsp?error=paymentFailed");
            }
        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect(req.getContextPath() + "/jsp/userDashboard.jsp?error=invalid");
        }
    }
}