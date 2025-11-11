import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for User operations
 */
public class UserDAO {
    private static final Logger logger = Logger.getLogger(UserDAO.class.getName());
    
    /**
     * Create a new user
     * @param user User object to create
     * @return true if successful, false otherwise
     */
    public boolean createUser(User user) {
        String query = "INSERT INTO users (username, email, password_hash, full_name, user_type) VALUES (?, ?, ?, ?, ?)";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, 
                user.getUsername(), 
                user.getEmail(), 
                user.getPasswordHash(), 
                user.getFullName(), 
                user.getUserType().getValue()
            );
            
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error creating user", e);
            return false;
        }
    }
    
    /**
     * Get user by username
     * @param username Username to search for
     * @return User object or null if not found
     */
    public User getUserByUsername(String username) {
        String query = "SELECT * FROM users WHERE username = ? AND is_active = TRUE";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, username);
            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting user by username", e);
        }
        
        return null;
    }
    
    /**
     * Get user by email
     * @param email Email to search for
     * @return User object or null if not found
     */
    public User getUserByEmail(String email) {
        String query = "SELECT * FROM users WHERE email = ? AND is_active = TRUE";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, email);
            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting user by email", e);
        }
        
        return null;
    }
    
    /**
     * Get user by ID
     * @param userId User ID to search for
     * @return User object or null if not found
     */
    public User getUserById(int userId) {
        String query = "SELECT * FROM users WHERE user_id = ? AND is_active = TRUE";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, userId);
            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting user by ID", e);
        }
        
        return null;
    }
    
    /**
     * Authenticate user with username and password
     * @param username Username
     * @param password Plain text password
     * @return User object if authentication successful, null otherwise
     */
    public User authenticateUser(String username, String password) {
        User user = getUserByUsername(username);
        if (user != null) {
            // Simple plain text password comparison
            if (password.equals(user.getPasswordHash())) {
                return user;
            }
        }
        return null;
    }
    
    /**
     * Update user information
     * @param user User object with updated information
     * @return true if successful, false otherwise
     */
    public boolean updateUser(User user) {
        String query = "UPDATE users SET username = ?, email = ?, full_name = ?, user_type = ?, updated_at = CURRENT_TIMESTAMP WHERE user_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, 
                user.getUsername(), 
                user.getEmail(), 
                user.getFullName(), 
                user.getUserType().getValue(),
                user.getUserId()
            );
            
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating user", e);
            return false;
        }
    }
    
    /**
     * Update user password
     * @param userId User ID
     * @param newPassword New plain text password
     * @return true if successful, false otherwise
     */
    public boolean updatePassword(int userId, String newPassword) {
        String query = "UPDATE users SET password_hash = ?, updated_at = CURRENT_TIMESTAMP WHERE user_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, newPassword, userId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating password", e);
            return false;
        }
    }
    
    /**
     * Deactivate user account
     * @param userId User ID
     * @return true if successful, false otherwise
     */
    public boolean deactivateUser(int userId) {
        String query = "UPDATE users SET is_active = FALSE, updated_at = CURRENT_TIMESTAMP WHERE user_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, userId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error deactivating user", e);
            return false;
        }
    }
    
    /**
     * Get all users
     * @return List of all active users
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String query = "SELECT * FROM users WHERE is_active = TRUE ORDER BY created_at DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query);
            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting all users", e);
        }
        
        return users;
    }
    
    /**
     * Check if username exists
     * @param username Username to check
     * @return true if exists, false otherwise
     */
    public boolean usernameExists(String username) {
        String query = "SELECT COUNT(*) FROM users WHERE username = ?";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, username);
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error checking username existence", e);
        }
        
        return false;
    }
    
    /**
     * Check if email exists
     * @param email Email to check
     * @return true if exists, false otherwise
     */
    public boolean emailExists(String email) {
        String query = "SELECT COUNT(*) FROM users WHERE email = ?";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, email);
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error checking email existence", e);
        }
        
        return false;
    }
    
    /**
     * Map ResultSet to User object
     * @param rs ResultSet
     * @return User object
     * @throws SQLException if mapping fails
     */
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setEmail(rs.getString("email"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setFullName(rs.getString("full_name"));
        user.setUserType(User.UserType.fromString(rs.getString("user_type")));
        user.setCreatedAt(rs.getTimestamp("created_at"));
        user.setUpdatedAt(rs.getTimestamp("updated_at"));
        user.setActive(rs.getBoolean("is_active"));
        return user;
    }
}
