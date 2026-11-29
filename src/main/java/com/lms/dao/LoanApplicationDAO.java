package com.lms.dao;

import com.lms.model.LoanApplication;
import java.sql.*;
import java.util.*;

public class LoanApplicationDAO {

    public static boolean submitLoanApplication(LoanApplication loan) {

        String sql = "INSERT INTO loan_application (user_id, loan_type, amount, tenure, status) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, loan.getUserId());
            ps.setString(2, loan.getLoanType());
            ps.setDouble(3, loan.getLoanAmount());
            ps.setInt(4, loan.getTenure());
            ps.setString(5, "PENDING");

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public static List<LoanApplication> getPendingLoans() {

        List<LoanApplication> list = new ArrayList<>();

        String sql = "SELECT * FROM loan_application WHERE status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LoanApplication loan = new LoanApplication();

                loan.setApplicationId(rs.getInt("application_id"));
                loan.setUserId(rs.getInt("user_id"));
                loan.setLoanType(rs.getString("loan_type"));
                loan.setLoanAmount(rs.getDouble("amount"));
                loan.setTenure(rs.getInt("tenure"));
                loan.setStatus(rs.getString("status"));

                list.add(loan);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static boolean rejectLoan(int applicationId) {

        String sql = "UPDATE loan_application SET status='REJECTED' WHERE application_id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}