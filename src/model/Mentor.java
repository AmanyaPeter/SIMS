package model;

import java.sql.Timestamp;

/**
 * Mentor model representing faculty or external mentors
 * who guide students in their income-generating projects
 */
public class Mentor {
    private int mentorId;
    private int userId;
    private String fullName;
    private String email;
    private String specialization; // Business, Tech, Agriculture, etc.
    private String organization; // University or External organization
    private String phoneNumber;
    private int activeProjectsCount;
    private Timestamp registeredAt;
    
    // Constructors
    public Mentor() {}
    
    public Mentor(int userId, String fullName, String email, 
                  String specialization, String organization) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.specialization = specialization;
        this.organization = organization;
        this.activeProjectsCount = 0;
    }
    
    // Getters and Setters
    public int getMentorId() {
        return mentorId;
    }
    
    public void setMentorId(int mentorId) {
        this.mentorId = mentorId;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    public String getOrganization() {
        return organization;
    }
    
    public void setOrganization(String organization) {
        this.organization = organization;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public int getActiveProjectsCount() {
        return activeProjectsCount;
    }
    
    public void setActiveProjectsCount(int activeProjectsCount) {
        this.activeProjectsCount = activeProjectsCount;
    }
    
    public Timestamp getRegisteredAt() {
        return registeredAt;
    }
    
    public void setRegisteredAt(Timestamp registeredAt) {
        this.registeredAt = registeredAt;
    }
    
    @Override
    public String toString() {
        return "Mentor{" +
                "mentorId=" + mentorId +
                ", fullName='" + fullName + '\'' +
                ", specialization='" + specialization + '\'' +
                ", organization='" + organization + '\'' +
                ", activeProjects=" + activeProjectsCount +
                '}';
    }
}
