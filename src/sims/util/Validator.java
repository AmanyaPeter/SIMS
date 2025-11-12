package sims.util;

/**
 * A utility class for input validation.
 * This class provides static methods for common validation tasks,
 * ensuring that user input is safe and correctly formatted.
 * All methods are static and do not maintain state.
 */
public class Validator {

    /**
     * Checks if a string is null or empty after trimming whitespace.
     * @param str The string to check.
     * @return true if the string is null or empty, false otherwise.
     */
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Validates an email address using a simple regex.
     * @param email The email address to validate.
     * @return true if the email address is valid, false otherwise.
     */
    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) {
            return false;
        }
        // A simple regex for email validation.
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    /**
     * Validates a password based on a minimum length.
     * @param password The password to validate.
     * @param minLength The minimum required length.
     * @return true if the password is valid, false otherwise.
     */
    public static boolean isValidPassword(String password, int minLength) {
        return password != null && password.length() >= minLength;
    }
}
