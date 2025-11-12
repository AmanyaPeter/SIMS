package sims.model;

/**
 * Represents a User in the SIMS system.
 * This is a simple Plain Old Java Object (POJO) to hold user data.
 * It is a non-executing data container.
 */
public class User {

    private int userId;
    private String username;
    private String passwordHash;
    private String email;
    private int roleId;

    public User() {}

    public User(String username, String passwordHash, String email, int roleId) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.roleId = roleId;
    }

    // Getters and Setters

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }
}
