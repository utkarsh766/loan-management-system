package com.lms.dao;

import com.lms.model.User;
import com.lms.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {

    /**
     * Returns the user when email and password are correct, otherwise null.
     * Accounts saved by the old version (plain text / SHA-256) still work and
     * are upgraded to a salted PBKDF2 hash on their first successful login.
     */
    public static User login(String email, String password) {

        User user = null;

        String sql = "SELECT * FROM users WHERE email=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    String stored = rs.getString("password");

                    if (PasswordUtil.verify(password, stored)) {
                        user = new User();
                        user.setUserId(rs.getInt("user_id"));
                        user.setName(rs.getString("name"));
                        user.setEmail(rs.getString("email"));
                        user.setRole(rs.getString("role"));
                        user.setAge(rs.getInt("age"));
                        user.setSalary(rs.getDouble("salary"));
                        user.setCreditScore(rs.getInt("credit_score"));

                        if (PasswordUtil.needsUpgrade(stored)) {
                            upgradePassword(con, user.getUserId(), password);
                        }
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

    private static void upgradePassword(Connection con, int userId, String plainPassword) {
        String sql = "UPDATE users SET password=? WHERE user_id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, PasswordUtil.hash(plainPassword));
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            // login still succeeds; the upgrade is tried again next time
            e.printStackTrace();
        }
    }
}
