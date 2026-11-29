package com.lms.dao;

import com.lms.model.LoanAccount;
import java.sql.*;
import java.util.*;

public class LoanStatusDAO {
    public static List<LoanAccount> getLoanStatus(int userId) {

        List<LoanAccount> list = new ArrayList<>();

        String sql =
            "SELECT la.account_id, la.application_id, la.approved_amount, " +
            "la.remaining_amount, la.emi_amount " +
            "FROM loan_account la " +
            "JOIN loan_application app ON la.application_id = app.application_id " +
            "WHERE app.user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                LoanAccount a = new LoanAccount();
                a.setAccountId(rs.getInt("account_id"));
                a.setApplicationId(rs.getInt("application_id"));
                a.setApprovedAmount(rs.getDouble("approved_amount"));
                a.setRemainingAmount(rs.getDouble("remaining_amount"));
                a.setEmiAmount(rs.getDouble("emi_amount"));                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}