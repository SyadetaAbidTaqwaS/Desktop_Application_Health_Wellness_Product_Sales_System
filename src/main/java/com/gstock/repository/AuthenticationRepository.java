package com.gstock.repository;

import com.gstock.models.User;
import com.gstock.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthenticationRepository {

    private Connection conn;
    private User currentUser;

    public User login(String username, String password) {
        try (Connection conn = DatabaseConnection.getConnection("root")) {
            String sql = "SELECT * FROM user WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setUserId(rs.getString("user_id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));
                return u;
            }
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }

    public void saveSession(User user) throws SQLException {
        currentUser = user;
        if (user.getRole().equals("Owner")) {
            conn = DatabaseConnection.getConnection("owner");
        } else {
            conn = DatabaseConnection.getConnection("kasir");
        }
    }

    public void logout() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        currentUser = null;
        conn = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public Connection getSession() {
        return conn;
    }
}
