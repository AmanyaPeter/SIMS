package sims.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * A utility class for password hashing.
 * This class provides static methods for hashing passwords using SHA-256.
 * It is a non-executing, safe class.
 */
public class PasswordUtils {

    /**
     * Hashes a password using SHA-256.
     * @param password The password to hash.
     * @return The hashed password.
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Verifies a password against a hash.
     * @param password The password to verify.
     * @param hash The hash to verify against.
     * @return true if the password is correct, false otherwise.
     */
    public static boolean verifyPassword(String password, String hash) {
        return hashPassword(password).equals(hash);
    }
}
