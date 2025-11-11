/**
 * Password utility class for basic password validation
 * Note: This implementation uses plain text passwords (not recommended for production)
 */
public class PasswordUtils {
    
    /**
     * Validate password length
     * @param password Password to validate
     * @return Validation result with message
     */
    public static PasswordValidationResult validatePassword(String password) {
        if (password == null || password.length() < 4) {
            return new PasswordValidationResult(false, "Password must be at least 4 characters long");
        }
        
        return new PasswordValidationResult(true, "Password is valid");
    }
    
    /**
     * Password validation result class
     */
    public static class PasswordValidationResult {
        private final boolean valid;
        private final String message;
        
        public PasswordValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
        
        public boolean isValid() {
            return valid;
        }
        
        public String getMessage() {
            return message;
        }
    }
}
