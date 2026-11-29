package com.lms.dao;

import com.lms.model.Eligibility;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EligibilityDAO {

    public static Eligibility getEligibility(int userId) {
        Eligibility eligibility = null;

        String sql = "SELECT user_id, age, salary, credit_score FROM users WHERE user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    eligibility = new Eligibility();
                    eligibility.setUserId(rs.getInt("user_id"));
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
}