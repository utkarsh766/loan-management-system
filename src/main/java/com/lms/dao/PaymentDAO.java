package com.lms.dao;

import com.lms.model.EmiPayment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    // ================= EMI PAYMENT =================
    public static boolean payEmi(int accountId) {

        String selectSql = "SELECT emi_amount, remaining_amount FROM loan_account WHERE account_id=?";
        String insertSql = "INSERT INTO emi_payment(account_id, emi_amount, payment_date, payment_status) " +
                           "VALUES (?, ?, CURDATE(), 'PAID')";
        String updateSql = "UPDATE loan_account SET remaining_amount = remaining_amount - ? WHERE account_id=?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            double emi;
            double remaining;

            // 1. Fetch EMI details
            try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                ps.setInt(1, accountId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        con.rollback();
                        return false;
                    }

                    emi = rs.getDouble("emi_amount");
                    remaining = rs.getDouble("remaining_amount");
                }
            }

            // 2. Check validity
            if (remaining <= 0) {
                con.rollback();
                return false;
            }

            // 3. Insert payment record
            int inserted;
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setInt(1, accountId);
                ps.setDouble(2, emi);
                inserted = ps.executeUpdate();
            }

            // 4. Update loan account
            int updated;
            try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                ps.setDouble(1, emi);
                ps.setInt(2, accountId);
                updated = ps.executeUpdate();
            }

            // 5. Commit or rollback safely
            if (inserted > 0 && updated > 0) {
                con.commit();
                return true;
            } else {
                con.rollback();
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= PAYMENT HISTORY =================
    public static List<EmiPayment> getPaymentHistory(int userId) {

        List<EmiPayment> list = new ArrayList<>();

        String sql =
                "SELECT ep.payment_id, ep.account_id, ep.emi_amount, ep.payment_date " +
                "FROM emi_payment ep " +
                "JOIN loan_account la ON ep.account_id = la.account_id " +
                "JOIN loan_application app ON la.application_id = app.application_id " +
                "WHERE app.user_id = ? " +
                "ORDER BY ep.payment_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    EmiPayment p = new EmiPayment();
                    p.setPaymentId(rs.getInt("payment_id"));
                    p.setAccountId(rs.getInt("account_id"));
                    p.setEmiAmount(rs.getDouble("emi_amount"));
                    p.setPaymentDate(rs.getDate("payment_date"));

                    list.add(p);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}