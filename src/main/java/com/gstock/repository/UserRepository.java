package com.gstock.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gstock.models.Model;
import com.gstock.models.User;
import com.gstock.utils.IdGenerator;

public class UserRepository {
    public static List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        String SQL = "SELECT user_id, username, role FROM user WHERE is_active = TRUE";
        ResultSet ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL).executeQuery();
        while (ps.next()) {
            User user = new User(
                    ps.getString("user_id"),
                    ps.getString("username"),
                    ps.getString("role"));
            users.add(user);
        }
        return users;
    }

    public static void add(String username, String role) throws SQLException {
        String SQL = "INSERT INTO user (user_id, password, username, role) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL);

        ps.setString(1, IdGenerator.generateNextId("user", "user_id", "USR"));
        ps.setString(2, (role.equals("Owner")) ? "admin1234" : "kasir1234");
        ps.setString(3, username);
        ps.setString(4, role);
        ps.executeUpdate();
    }

    public static void remove(String userId) throws SQLException {
        String SQL = "UPDATE user SET is_active = FALSE WHERE user_id = ?";
        PreparedStatement ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL);
        ps.setString(1, userId);
        ps.executeUpdate();
    }
}
