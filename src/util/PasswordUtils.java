package util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * Password utility class for secure password hashing
 * Uses SHA-256 + Base64 encoding for password security
 */
public class PasswordUtils {
    private static final String ALGORITHM = "SHA-256";
    
    /**
     * Hash a password using SHA-256 and encode with Base64
     * @param password Plain text password
     * @return Base64 encoded SHA-256 hash
     * @throws RuntimeException if hashing fails
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance(ALGORITHM);
            byte[] hashBytes = digest.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password: " + e.getMessage(), e);
        }
    }
    
    /**
     * Verify a password against a stored hash
     * @param password Plain text password to verify
     * @param storedHash Stored Base64 encoded hash
     * @return true if password matches, false otherwise
     */
    public static boolean verifyPassword(String password, String storedHash) {
        String hashToCheck = hashPassword(password);
        return hashToCheck.equals(storedHash);
    }
    
    /**
     * Validate password meets minimum requirements
     * @param password Password to validate
     * @return true if valid, false otherwise
     */
    public static boolean validatePassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            return false;
        }
        // Minimum 6 characters for basic security
        return password.length() >= 6;
    }
    
    /**
     * Get validation message for password requirements
     * @return String describing password requirements
     */
    public static String getPasswordRequirements() {
        return "Password must be at least 6 characters long";
    }
}
