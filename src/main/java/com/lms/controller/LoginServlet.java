 package com.lms.controller;

import com.lms.dao.LoginDAO;
import com.lms.model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {

            String email = req.getParameter("email");
            String password = req.getParameter("password");
            // 🔴 basic validation
            if (email == null || password == null ||
                email.trim().isEmpty() || password.trim().isEmpty()) {
                res.sendRedirect(req.getContextPath() + "/jsp/login.jsp?error=empty");
                return;
            }
            
            email = email.trim();
            password = password.trim();
            User user = LoginDAO.login(email,password);

            if (user != null) {

                // ❌ Prevent session fixation
                HttpSession oldSession = req.getSession(false);
                if (oldSession != null) {
                    oldSession.invalidate();
                }

                // ✅ Create new session
                HttpSession session = req.getSession(true);
                session.setAttribute("userId", user.getUserId());
                session.setAttribute("role", user.getRole());
                session.setAttribute("name", user.getName());
                session.setAttribute("user", user);

                session.setMaxInactiveInterval(30 * 60);

                // ❌ prevent caching
                res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
                res.setHeader("Pragma", "no-cache");
                res.setDateHeader("Expires", 0);

                // ✅ role redirect
                if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                    res.sendRedirect(req.getContextPath() + "/jsp/adminDashboard.jsp");
                } else {
                    res.sendRedirect(req.getContextPath() + "/jsp/userDashboard.jsp");
                }

            } else {
                res.sendRedirect(req.getContextPath() + "/jsp/login.jsp?error=invalid");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect(req.getContextPath() + "/jsp/login.jsp?error=server");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.sendRedirect(req.getContextPath() + "/jsp/login.jsp");
    }
}