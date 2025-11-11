package util;

import model.User;

/**
 * Session management utility for maintaining user session state
 * Tracks currently logged-in user across the application
 */
public class SessionManager {
    private static User currentUser = null;
    private static long sessionStartTime = 0;
    
    // Private constructor to prevent instantiation
    private SessionManager() {}
    
    /**
     * Login user and start session
     * @param user User object
     */
    public static void login(User user) {
        currentUser = user;
        sessionStartTime = System.currentTimeMillis();
    }
    
    /**
     * Logout current user and clear session
     */
    public static void logout() {
        currentUser = null;
        sessionStartTime = 0;
    }
    
    /**
     * Get currently logged-in user
     * @return User object or null if not logged in
     */
    public static User getCurrentUser() {
        return currentUser;
    }
    
    /**
     * Check if user is logged in
     * @return true if logged in, false otherwise
     */
    public static boolean isLoggedIn() {
        return currentUser != null;
    }
    
    /**
     * Check if current user is admin
     * @return true if admin, false otherwise
     */
    public static boolean isAdmin() {
        return isLoggedIn() && currentUser.getRole() == User.UserRole.ADMIN;
    }
    
    /**
     * Check if current user is student
     * @return true if student, false otherwise
     */
    public static boolean isStudent() {
        return isLoggedIn() && currentUser.getRole() == User.UserRole.STUDENT;
    }
    
    /**
     * Check if current user is mentor
     * @return true if mentor, false otherwise
     */
    public static boolean isMentor() {
        return isLoggedIn() && currentUser.getRole() == User.UserRole.MENTOR;
    }
    
    /**
     * Get current user's full name
     * @return Full name or "Guest" if not logged in
     */
    public static String getCurrentUserName() {
        return isLoggedIn() ? currentUser.getFullName() : "Guest";
    }
    
    /**
     * Get current user's ID
     * @return User ID or -1 if not logged in
     */
    public static int getCurrentUserId() {
        return isLoggedIn() ? currentUser.getUserId() : -1;
    }
    
    /**
     * Get session duration in minutes
     * @return Session duration in minutes
     */
    public static long getSessionDuration() {
        if (!isLoggedIn()) {
            return 0;
        }
        return (System.currentTimeMillis() - sessionStartTime) / (1000 * 60);
    }
}
