package com.lms.dao;

import com.lms.model.LoanApplication;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO {

    // =========================
    // 1. APPLY LOAN
    // =========================
    public static boolean applyLoan(LoanApplication loan) {
        String sql =
            "INSERT INTO loan_application (user_id, loan_type, loan_amount, tenure, status) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, loan.getUserId());
            ps.setString(2, loan.getLoanType());
            ps.setDouble(3, loan.getLoanAmount());
            ps.setInt(4, loan.getTenure());

            // default status safety
            String status = (loan.getStatus() == null || loan.getStatus().trim().isEmpty())
                    ? "PENDING"
                    : loan.getStatus();

            ps.setString(5, status);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ applyLoan FAILED for userId=" + loan.getUserId());
            e.printStackTrace();
            return false;
        }
    }

    // =========================
    // 2. UPDATE STATUS
    // =========================
    public static boolean updateLoanStatus(int applicationId, String status) {
        String sql = "UPDATE loan_application SET status=? WHERE application_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, applicationId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ updateLoanStatus FAILED");
            e.printStackTrace();
            return false;
        }
    }

    // =========================
    // 3. GET PENDING LOANS
    // =========================
    public static List<LoanApplication> getPendingLoans() {

        List<LoanApplication> loans = new ArrayList<>();

        String sql =
            "SELECT application_id, user_id, loan_type, loan_amount, tenure, status " +
            "FROM loan_application WHERE status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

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

        } catch (SQLException e) {
            System.out.println("❌ getPendingLoans FAILED");
            e.printStackTrace();
        }

        return loans;
    }

    // =========================
    // 4. TOTAL APPROVED LOAN
    // =========================
    public static double getTotalLoanByUser(int userId) {

        double total = 0;

        String sql =
            "SELECT IFNULL(SUM(loan_amount), 0) " +
            "FROM loan_application " +
            "WHERE user_id=? AND status='APPROVED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble(1);
            }

        } catch (SQLException e) {
            System.out.println("❌ getTotalLoanByUser FAILED");
            e.printStackTrace();
        }

        return total;
    }
}