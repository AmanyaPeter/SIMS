/**
 * Session management utility for SIMS2
 * Handles current user session and application state
 */
public class SessionManager {
    private static User currentUser;
    private static boolean isLoggedIn = false;
    
    /**
     * Set the current logged-in user
     * @param user User object
     */
    public static void setCurrentUser(User user) {
        currentUser = user;
        isLoggedIn = (user != null);
    }
    
    /**
     * Get the current logged-in user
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
        return isLoggedIn && currentUser != null;
    }
    
    /**
     * Logout current user
     */
    public static void logout() {
        currentUser = null;
        isLoggedIn = false;
    }
    
    /**
     * Check if current user is admin
     * @return true if admin, false otherwise
     */
    public static boolean isAdmin() {
        return isLoggedIn() && currentUser.getUserType() == User.UserType.ADMIN;
    }
    
    /**
     * Check if current user is student
     * @return true if student, false otherwise
     */
    public static boolean isStudent() {
        return isLoggedIn() && currentUser.getUserType() == User.UserType.STUDENT;
    }
    
    /**
     * Check if current user is teacher
     * @return true if teacher, false otherwise
     */
    public static boolean isTeacher() {
        return isLoggedIn() && currentUser.getUserType() == User.UserType.TEACHER;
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
}
