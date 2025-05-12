package com.interlink.service;

import com.interlink.model.User;
import com.interlink.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UserDatabaseService implements UserService {

    @Override
    public void saveUser(User user) {
        String sql = "INSERT INTO intern (fullName, email) VALUES (?, ?)";
        try (Connection conn = DBConnection.get();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getFirstName() + " " + user.getSurname());
            ps.setString(2, user.getEmail());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    user.setId(keys.getLong(1));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT internId, fullName, email FROM intern";

        try (Connection conn = DBConnection.get();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User u = new User();
                u.setId(rs.getLong("internId"));

                String[] parts = rs.getString("fullName").split(" ", 2);
                u.setFirstName(parts[0]);
                u.setSurname(parts.length > 1 ? parts[1] : "");

                u.setEmail(rs.getString("email"));
                list.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateAllUsers(List<User> users) {
        String sql = "UPDATE intern SET fullName = ?, email = ? WHERE internId = ?";

        try (Connection conn = DBConnection.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (User u : users) {
                ps.setString(1, u.getFirstName() + " " + u.getSurname());
                ps.setString(2, u.getEmail());
                ps.setLong(3, u.getId());
                ps.addBatch();
            }
            ps.executeBatch();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
