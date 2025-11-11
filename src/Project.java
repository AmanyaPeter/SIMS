import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Project model class for SIMS2
 */
public class Project {
    private int projectId;
    private int studentId;
    private String projectName;
    private String description;
    private String filePath;
    private String fileName;
    private long fileSize;
    private Timestamp submissionDate;
    private ProjectStatus status;
    private BigDecimal grade;
    private String feedback;
    
    public enum ProjectStatus {
        SUBMITTED("submitted"),
        UNDER_REVIEW("under_review"),
        APPROVED("approved"),
        REJECTED("rejected");
        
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
            return SUBMITTED; // Default
        }
    }
    
    // Constructors
    public Project() {}
    
    public Project(int studentId, String projectName, String description) {
        this.studentId = studentId;
        this.projectName = projectName;
        this.description = description;
        this.status = ProjectStatus.SUBMITTED;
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
    
    public String getFilePath() {
        return filePath;
    }
    
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    
    public String getFileName() {
        return fileName;
    }
    
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
    
    public long getFileSize() {
        return fileSize;
    }
    
    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }
    
    public Timestamp getSubmissionDate() {
        return submissionDate;
    }
    
    public void setSubmissionDate(Timestamp submissionDate) {
        this.submissionDate = submissionDate;
    }
    
    public ProjectStatus getStatus() {
        return status;
    }
    
    public void setStatus(ProjectStatus status) {
        this.status = status;
    }
    
    public BigDecimal getGrade() {
        return grade;
    }
    
    public void setGrade(BigDecimal grade) {
        this.grade = grade;
    }
    
    public String getFeedback() {
        return feedback;
    }
    
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
    
    @Override
    public String toString() {
        return "Project{" +
                "projectId=" + projectId +
                ", studentId=" + studentId +
                ", projectName='" + projectName + '\'' +
                ", description='" + description + '\'' +
                ", fileName='" + fileName + '\'' +
                ", submissionDate=" + submissionDate +
                ", status=" + status +
                ", grade=" + grade +
                '}';
    }
}
