package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Project model representing student income-generating activities
 * Examples: Small business ventures, freelance work, side hustles
 */
public class Project {
    private int projectId;
    private int studentId;
    private String projectName;
    private String description;
    private String projectType; // Business, Freelance, Agriculture, Tech, Crafts, etc.
    private BigDecimal initialCapital;
    private BigDecimal currentRevenue;
    private ProjectStatus status;
    private Timestamp startDate;
    private Timestamp lastUpdated;
    private Integer mentorId; // Optional mentor assignment
    
    public enum ProjectStatus {
        PLANNING("planning"),
        ACTIVE("active"),
        PAUSED("paused"),
        COMPLETED("completed"),
        DISCONTINUED("discontinued");
        
        private final String value;
        
        ProjectStatus(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
        
        public static ProjectStatus fromString(String value) {
            for (ProjectStatus status : ProjectStatus.values()) {
                if (status.value.equalsIgnoreCase(value)) {
                    return status;
                }
            }
            return PLANNING;
        }
    }
    
    // Constructors
    public Project() {}
    
    public Project(int studentId, String projectName, String description, 
                   String projectType, BigDecimal initialCapital) {
        this.studentId = studentId;
        this.projectName = projectName;
        this.description = description;
        this.projectType = projectType;
        this.initialCapital = initialCapital;
        this.currentRevenue = BigDecimal.ZERO;
        this.status = ProjectStatus.PLANNING;
    }
    
    // Getters and Setters
    public int getProjectId() {
        return projectId;
    }
    
    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }
    
    public int getStudentId() {
        return studentId;
    }
    
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    
    public String getProjectName() {
        return projectName;
    }
    
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getProjectType() {
        return projectType;
    }
    
    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }
    
    public BigDecimal getInitialCapital() {
        return initialCapital;
    }
    
    public void setInitialCapital(BigDecimal initialCapital) {
        this.initialCapital = initialCapital;
    }
    
    public BigDecimal getCurrentRevenue() {
        return currentRevenue;
    }
    
    public void setCurrentRevenue(BigDecimal currentRevenue) {
        this.currentRevenue = currentRevenue;
    }
    
    public ProjectStatus getStatus() {
        return status;
    }
    
    public void setStatus(ProjectStatus status) {
        this.status = status;
    }
    
    public Timestamp getStartDate() {
        return startDate;
    }
    
    public void setStartDate(Timestamp startDate) {
        this.startDate = startDate;
    }
    
    public Timestamp getLastUpdated() {
        return lastUpdated;
    }
    
    public void setLastUpdated(Timestamp lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
    
    public Integer getMentorId() {
        return mentorId;
    }
    
    public void setMentorId(Integer mentorId) {
        this.mentorId = mentorId;
    }
    
    @Override
    public String toString() {
        return "Project{" +
                "projectId=" + projectId +
                ", projectName='" + projectName + '\'' +
                ", projectType='" + projectType + '\'' +
                ", status=" + status +
                ", revenue=" + currentRevenue +
                '}';
    }
}
