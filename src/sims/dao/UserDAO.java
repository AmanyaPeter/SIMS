package sims.dao;

import sims.model.User;
import sims.util.DatabaseConnection;
import sims.util.PasswordUtils;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object for User operations.
 * This class is responsible for all database interactions related to Users.
 * It references queries from queries.sql and is a non-executing, safe class.
 */
public class UserDAO {

    /**
     * Inserts a new user into the database.
     * This method references the 'Insert User' query from queries.sql.
     * @param user The User object to be created.
     * @return true if the user was created successfully, false otherwise.
     */
    public boolean createUser(User user) {
        // Query ref: queries.sql -> 'Insert User'
        String query = "INSERT INTO Users (username, password_hash, email, role_id) VALUES (?, ?, ?, ?)";
        try {
            String hashedPassword = PasswordUtils.hashPassword(user.getPasswordHash());
            int result = DatabaseConnection.executeUpdate(query,
                user.getUsername(),
                hashedPassword,
                user.getEmail(),
                user.getRoleId()
            );
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace(); // Replace with a proper logger in a real application
            return false;
        }
    }

    /**
     * Retrieves a user from the database by their username.
     * This method references the 'Get User by Username (login)' query from queries.sql.
     * @param username The username of the user to retrieve.
     * @return a User object if found, null otherwise.
     */
    public User getUserByUsername(String username) {
        // Query ref: queries.sql -> 'Get User by Username (login)'
        String query = "SELECT u.*, r.role_name FROM Users u INNER JOIN Roles r ON u.role_id = r.role_id WHERE u.username = ?";
        User user = null;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    user = mapResultSetToUser(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Replace with a proper logger in a real application
        }
        return user;
    }

    /**
     * Maps a ResultSet to a User object.
     * This is a helper method to avoid code duplication.
     * @param rs The ResultSet to map.
     * @return A User object.
     * @throws SQLException if a database error occurs.
     */
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setEmail(rs.getString("email"));
        user.setRoleId(rs.getInt("role_id"));
        return user;
    }
}
