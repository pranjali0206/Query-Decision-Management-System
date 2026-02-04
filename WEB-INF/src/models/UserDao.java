package models;

import utils.DBConnect;
import java.sql.*;
import java.util.*;

/**
 * Data Access Object for the USERS table.
 */
public class UserDao {
    /**
     * Returns a list of all users, each with their assigned Role object.
     */
    public static List<User> listAll() throws SQLException {
        String sql =
            "SELECT u.user_id, u.name, u.email, u.password, u.created_at, " +
            "r.role_id, r.role_name " +
            "FROM users u " +
            "JOIN roles r ON u.role_id = r.role_id " +
            "ORDER BY u.created_at DESC";

        List<User> users = new ArrayList<>();

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setCreatedAt(rs.getTimestamp("created_at"));
                Role r = new Role();
                r.setRoleId(rs.getInt("role_id"));
                r.setRoleName(rs.getString("role_name"));
                u.setRole(r);

                users.add(u);
            }
        }
        return users;
    }

    /**
     * Updates only the role_id column based on roleName. Useful for admin role changes.
     */
    public static void updateRole(int userId, String roleName) throws SQLException {
        String sql = "UPDATE users SET role_id = (" +
                     "  SELECT role_id FROM roles WHERE role_name = ?" +
                     ") WHERE user_id = ?";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roleName);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }
}
