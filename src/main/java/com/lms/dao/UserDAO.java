package com.lms.dao;

import com.lms.model.User;
import com.lms.model.Eligibility;
import com.lms.model.LoanApplication;
import com.lms.util.PasswordUtil;

import java.sql.*;
import java.util.*;

public class UserDAO {

    public static final int ERROR = 0;
    public static final int SUCCESS = 1;
    public static final int EMAIL_EXISTS = 2;

    // =========================
    // USER FINANCIAL DETAILS
    // =========================
    public static Eligibility getUserFinancials(int userId) {

        Eligibility eligibility = null;

        String sql = "SELECT age, salary, credit_score FROM users WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    eligibility = new Eligibility();
                    eligibility.setUserId(userId);
                    eligibility.setAge(rs.getInt("age"));
                    eligibility.setSalary(rs.getDouble("salary"));
                    eligibility.setCreditScore(rs.getInt("credit_score"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return eligibility;
    }

    // =========================
    // REGISTER USER
    // =========================
    public static int registerUser(User u) {

        String checkSql = "SELECT user_id FROM users WHERE email=?";
        String insertSql =
                "INSERT INTO users (name, email, password, age, salary, credit_score, role) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // check email exists
            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setString(1, u.getEmail());

                try (ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next()) {
                        return EMAIL_EXISTS;
                    }
                }
            }

            // insert user
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {

                ps.setString(1, u.getName());
                ps.setString(2, u.getEmail());
                ps.setString(3, u.getPassword());
                ps.setInt(4, u.getAge());
                ps.setDouble(5, u.getSalary());
                ps.setInt(6, u.getCreditScore());
                ps.setString(7, "USER");

                return ps.executeUpdate() > 0 ? SUCCESS : ERROR;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    // =========================
    // GET USER LOANS
    // =========================
    public static List<LoanApplication> getUserLoans(int userId) {

        List<LoanApplication> loans = new ArrayList<>();

        String sql =
                "SELECT application_id, user_id, loan_type, loan_amount, tenure, status " +
                "FROM loan_application WHERE user_id=? ORDER BY application_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    LoanApplication loan = new LoanApplication();

                    loan.setApplicationId(rs.getInt("application_id"));
                    loan.setUserId(rs.getInt("user_id"));
                    loan.setLoanType(rs.getString("loan_type"));
                    loan.setLoanAmount(rs.getDouble("loan_amount"));
                    loan.setTenure(rs.getInt("tenure"));
                    loan.setStatus(rs.getString("status"));

                    loans.add(loan);
                }
            }

        } catch (Exception e) {
            System.out.println("❌ Error in getUserLoans()");
            e.printStackTrace();
        }

        return loans;
    }

    // =========================
    // LOGIN VALIDATION (FIXED & CLEAN)
    // =========================
    public static User validateUser(String email, String password) {

        User user = null;

        String sql =
                "SELECT user_id, name, email, age, salary, credit_score, role, password " +
                "FROM users WHERE email=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String dbPassword = rs.getString("password");

                    // compare against the stored hash
                    if (PasswordUtil.verify(password, dbPassword)) {

                        user = new User();
                        user.setUserId(rs.getInt("user_id"));
                        user.setName(rs.getString("name"));
                        user.setEmail(rs.getString("email"));
                        user.setAge(rs.getInt("age"));
                        user.setSalary(rs.getDouble("salary"));
                        user.setCreditScore(rs.getInt("credit_score"));
                        user.setRole(rs.getString("role"));
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

    // =========================
    // GET USER BY ID
    // =========================
    public static User getUserById(int userId) {

        User user = null;

        String sql = "SELECT * FROM users WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setAge(rs.getInt("age"));
                    user.setSalary(rs.getDouble("salary"));
                    user.setCreditScore(rs.getInt("credit_score"));
                    user.setRole(rs.getString("role"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
}