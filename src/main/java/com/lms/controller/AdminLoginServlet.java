package com.lms.controller;

import com.lms.dao.LoginDAO;
import com.lms.model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AdminLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            User user = LoginDAO.login(email, password);

            if (user != null && "ADMIN".equalsIgnoreCase(user.getRole())) {
                HttpSession oldSession = req.getSession(false);
                if (oldSession != null) oldSession.invalidate(); // prevent session fixation
                HttpSession session = req.getSession(true);

                session.setAttribute("userId", user.getUserId());
                session.setAttribute("role", "ADMIN");
                session.setAttribute("name", user.getName());
                session.setMaxInactiveInterval(30 * 60);

                res.sendRedirect(req.getContextPath() + "/jsp/adminDashboard.jsp");
            } else {
                res.sendRedirect(req.getContextPath() + "/jsp/adminLogin.jsp?error=invalid");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect(req.getContextPath() + "/jsp/adminLogin.jsp?error=invalid");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate(); // remove session
        }

        res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        res.setHeader("Pragma", "no-cache");
        res.setDateHeader("Expires", 0);

        res.sendRedirect(req.getContextPath() + "/jsp/adminLogin.jsp");
    }
}