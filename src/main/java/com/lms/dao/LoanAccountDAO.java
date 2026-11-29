package com.lms.dao;

import com.lms.model.LoanAccount;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanAccountDAO {

    // =========================
    // CREATE LOAN ACCOUNT
    // =========================
    public static boolean createAccount(int applicationId, double approvedAmount, double emiAmount) {

        String sql =
            "INSERT INTO loan_account (application_id, approved_amount, remaining_amount, emi_amount) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);
            ps.setDouble(2, approvedAmount);
            ps.setDouble(3, approvedAmount);
            ps.setDouble(4, emiAmount); // ✅ NO modification

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // GET ACCOUNT BY ID
    // =========================
    public static LoanAccount getAccountById(int accountId) {

        LoanAccount account = null;

        String sql = "SELECT * FROM loan_account WHERE account_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    account = new LoanAccount();

                    account.setAccountId(rs.getInt("account_id"));
                    account.setApplicationId(rs.getInt("application_id"));
                    account.setApprovedAmount(rs.getDouble("approved_amount"));
                    account.setRemainingAmount(rs.getDouble("remaining_amount"));

                    // ✅ IMPORTANT FIX: NO division or rounding here
                    account.setEmiAmount(rs.getDouble("emi_amount"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return account;
    }

    // =========================
    // GET ALL ACCOUNTS BY USER
    // =========================
    public static List<LoanAccount> getAccountsByUser(int userId) {

        List<LoanAccount> list = new ArrayList<>();

        String sql =
            "SELECT la.* FROM loan_account la " +
            "JOIN loan_application app ON la.application_id = app.application_id " +
            "WHERE app.user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    LoanAccount account = new LoanAccount();

                    account.setAccountId(rs.getInt("account_id"));
                    account.setApplicationId(rs.getInt("application_id"));
                    account.setApprovedAmount(rs.getDouble("approved_amount"));
                    account.setRemainingAmount(rs.getDouble("remaining_amount"));

                    // ✅ CRITICAL: raw DB value only
                    account.setEmiAmount(rs.getDouble("emi_amount"));

                    list.add(account);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}