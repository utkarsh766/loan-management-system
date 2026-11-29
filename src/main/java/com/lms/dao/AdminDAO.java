package com.lms.dao;

import com.lms.service.EmiCalculatorService;
import com.lms.service.InterestRates;

import com.lms.model.LoanApplication;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    // ================= FETCH PENDING LOANS =================
    public static List<LoanApplication> getPendingLoans() {

        List<LoanApplication> list = new ArrayList<>();

        String sql =
            "SELECT la.application_id, la.user_id, la.loan_amount, la.loan_type, la.tenure, la.status, " +
            "u.name, u.email, u.credit_score " +
            "FROM loan_application la " +
            "JOIN users u ON la.user_id = u.user_id " +
            "WHERE la.status='PENDING' " +
            "ORDER BY la.application_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                LoanApplication loan = new LoanApplication();
                loan.setApplicationId(rs.getInt("application_id"));
                loan.setUserId(rs.getInt("user_id"));
                loan.setLoanAmount(rs.getDouble("loan_amount"));
                loan.setLoanType(rs.getString("loan_type"));
                loan.setTenure(rs.getInt("tenure"));
                loan.setStatus(rs.getString("status"));

                // extra user info (admin view)
                loan.setUserName(rs.getString("name"));
                loan.setUserEmail(rs.getString("email"));
                loan.setCreditScore(rs.getInt("credit_score"));

                list.add(loan);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= APPROVE LOAN (FIXED FLOW) =================
    public static boolean approveLoan(int applicationId) {

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // 1. Get loan details
            String selectSql =
                "SELECT loan_amount, tenure, loan_type FROM loan_application WHERE application_id=? AND status='PENDING'";

            PreparedStatement ps1 = con.prepareStatement(selectSql);
            ps1.setInt(1, applicationId);

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                con.rollback();
                return false;
            }

            double amount = rs.getDouble("loan_amount");
            int tenure = rs.getInt("tenure");
            String loanType = rs.getString("loan_type");

            // 2. EMI calculation (rate depends on the loan type)
            double rate = InterestRates.forLoanType(loanType);
            double emi = EmiCalculatorService.calculateEmi(amount, rate, tenure);
            if (emi <= 0) {
                con.rollback();
                return false;
            }

            // 3. Insert into loan_account (ACTIVE LOAN CREATION)
            String insertSql =
                "INSERT INTO loan_account (application_id, approved_amount, remaining_amount, emi_amount) " +
                "VALUES (?, ?, ?, ?)";

            PreparedStatement ps2 = con.prepareStatement(insertSql);
            ps2.setInt(1, applicationId);
            ps2.setDouble(2, amount);
            ps2.setDouble(3, amount);
            ps2.setDouble(4, emi);

            int inserted = ps2.executeUpdate();

            // 4. Update loan_application status
            String updateSql =
                "UPDATE loan_application SET status='APPROVED' WHERE application_id=?";

            PreparedStatement ps3 = con.prepareStatement(updateSql);
            ps3.setInt(1, applicationId);

            int updated = ps3.executeUpdate();

            // 5. Commit or rollback
            if (inserted > 0 && updated > 0) {
                con.commit();
                return true;
            } else {
                con.rollback();
                return false;
            }

        } catch (Exception e) {

            try {
                if (con != null) con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
            return false;

        } finally {
            try {
                if (con != null) con.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // ================= REJECT LOAN =================
    public static boolean rejectLoan(int applicationId) {

        String sql = "UPDATE loan_application SET status='REJECTED' WHERE application_id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}