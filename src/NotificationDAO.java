import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Notification operations
 */
public class NotificationDAO {
    private static final Logger logger = Logger.getLogger(NotificationDAO.class.getName());
    
    /**
     * Create a new notification
     * @param notification Notification object to create
     * @return true if successful, false otherwise
     */
    public boolean createNotification(Notification notification) {
        String query = "INSERT INTO notifications (user_id, title, message, notification_type, is_read, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, 
                notification.getUserId(),
                notification.getTitle(), 
                notification.getMessage(),
                notification.getNotificationType().getValue(),
                notification.isRead(),
                notification.getCreatedAt()
            );
            
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error creating notification", e);
            return false;
        }
    }
    
    /**
     * Get notification by ID
     * @param notificationId Notification ID
     * @return Notification object or null if not found
     */
    public Notification getNotificationById(int notificationId) {
        String query = "SELECT * FROM notifications WHERE notification_id = ?";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, notificationId);
            if (rs.next()) {
                return mapResultSetToNotification(rs);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting notification by ID", e);
        }
        
        return null;
    }
    
    /**
     * Get all notifications for a specific user
     * @param userId User ID
     * @return List of notifications
     */
    public List<Notification> getNotificationsByUserId(int userId) {
        List<Notification> notifications = new ArrayList<>();
        String query = "SELECT * FROM notifications WHERE user_id = ? ORDER BY created_at DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, userId);
            while (rs.next()) {
                notifications.add(mapResultSetToNotification(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting notifications by user ID", e);
        }
        
        return notifications;
    }
    
    /**
     * Get unread notifications for a specific user
     * @param userId User ID
     * @return List of unread notifications
     */
    public List<Notification> getUnreadNotificationsByUserId(int userId) {
        List<Notification> notifications = new ArrayList<>();
        String query = "SELECT * FROM notifications WHERE user_id = ? AND is_read = FALSE ORDER BY created_at DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, userId);
            while (rs.next()) {
                notifications.add(mapResultSetToNotification(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting unread notifications by user ID", e);
        }
        
        return notifications;
    }
    
    /**
     * Get all notifications (for admin view)
     * @return List of all notifications
     */
    public List<Notification> getAllNotifications() {
        List<Notification> notifications = new ArrayList<>();
        String query = "SELECT n.*, u.full_name as user_name FROM notifications n " +
                      "JOIN users u ON n.user_id = u.user_id " +
                      "ORDER BY n.created_at DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query);
            while (rs.next()) {
                notifications.add(mapResultSetToNotification(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting all notifications", e);
        }
        
        return notifications;
    }
    
    /**
     * Mark notification as read
     * @param notificationId Notification ID
     * @return true if successful, false otherwise
     */
    public boolean markAsRead(int notificationId) {
        String query = "UPDATE notifications SET is_read = TRUE WHERE notification_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, notificationId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error marking notification as read", e);
            return false;
        }
    }
    
    /**
     * Mark all notifications as read for a user
     * @param userId User ID
     * @return true if successful, false otherwise
     */
    public boolean markAllAsRead(int userId) {
        String query = "UPDATE notifications SET is_read = TRUE WHERE user_id = ? AND is_read = FALSE";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, userId);
            return result >= 0; // 0 is valid if no unread notifications
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error marking all notifications as read", e);
            return false;
        }
    }
    
    /**
     * Delete notification
     * @param notificationId Notification ID
     * @return true if successful, false otherwise
     */
    public boolean deleteNotification(int notificationId) {
        String query = "DELETE FROM notifications WHERE notification_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, notificationId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error deleting notification", e);
            return false;
        }
    }
    
    /**
     * Get notification count for a user
     * @param userId User ID
     * @return Number of notifications
     */
    public int getNotificationCount(int userId) {
        String query = "SELECT COUNT(*) FROM notifications WHERE user_id = ?";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, userId);
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting notification count", e);
        }
        
        return 0;
    }
    
    /**
     * Get unread notification count for a user
     * @param userId User ID
     * @return Number of unread notifications
     */
    public int getUnreadNotificationCount(int userId) {
        String query = "SELECT COUNT(*) FROM notifications WHERE user_id = ? AND is_read = FALSE";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, userId);
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting unread notification count", e);
        }
        
        return 0;
    }
    
    /**
     * Map ResultSet to Notification object
     * @param rs ResultSet
     * @return Notification object
     * @throws SQLException if mapping fails
     */
    private Notification mapResultSetToNotification(ResultSet rs) throws SQLException {
        Notification notification = new Notification();
        notification.setNotificationId(rs.getInt("notification_id"));
        notification.setUserId(rs.getInt("user_id"));
        notification.setTitle(rs.getString("title"));
        notification.setMessage(rs.getString("message"));
        notification.setNotificationType(Notification.NotificationType.fromString(rs.getString("notification_type")));
        notification.setRead(rs.getBoolean("is_read"));
        notification.setCreatedAt(rs.getTimestamp("created_at"));
        return notification;
    }
}
