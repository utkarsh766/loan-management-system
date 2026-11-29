package com.lms.controller;

import com.lms.dao.AdminDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoanRejectServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            res.sendRedirect(req.getContextPath() + "/jsp/login.jsp");
            return;
        }

        String idParam = req.getParameter("applicationId");
        int applicationId;

        try {
            applicationId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            res.sendRedirect(req.getContextPath() + "/jsp/adminDashboard.jsp?msg=error");
            return;
        }

        boolean rejected = AdminDAO.rejectLoan(applicationId);

        if (rejected) {
            res.sendRedirect(req.getContextPath() + "/jsp/adminDashboard.jsp?msg=rejected");
        } else {
            res.sendRedirect(req.getContextPath() + "/jsp/adminDashboard.jsp?msg=error");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.sendRedirect(req.getContextPath() + "/jsp/adminDashboard.jsp");
    }
}