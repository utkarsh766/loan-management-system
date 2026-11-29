package com.lms.controller;

import com.lms.dao.UserDAO;
import com.lms.model.User;
import com.lms.util.PasswordUtil;
import com.lms.util.ValidationUtil;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            String name = req.getParameter("name").trim();
            String email = req.getParameter("email").trim();
            String password = req.getParameter("password").trim();

            int age = Integer.parseInt(req.getParameter("age"));
            double salary = Double.parseDouble(req.getParameter("salary"));
            int creditScore = Integer.parseInt(req.getParameter("creditScore"));

            if (name.isEmpty()
                    || !ValidationUtil.isValidEmail(email)
                    || !ValidationUtil.isValidPassword(password)
                    || !ValidationUtil.isValidAge(age)
                    || !ValidationUtil.isValidSalary(salary)
                    || !ValidationUtil.isValidCreditScore(creditScore)) {
                res.sendRedirect("jsp/register.jsp?error=invalid");
                return;
            }

            User u = new User();
            u.setName(name);
            u.setEmail(email);
            u.setPassword(PasswordUtil.hash(password)); // never store the plain password
            u.setAge(age);
            u.setSalary(salary);
            u.setCreditScore(creditScore);
            u.setRole("USER");

            int result = UserDAO.registerUser(u);

            if (result == 1) {
                res.sendRedirect("jsp/register.jsp?success=1");

            } else if (result == 2) {
                res.sendRedirect("jsp/register.jsp?error=exists");

            } else {
                res.sendRedirect("jsp/register.jsp?error=server");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("jsp/register.jsp?error=invalid");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.sendRedirect("jsp/register.jsp");
    }
}