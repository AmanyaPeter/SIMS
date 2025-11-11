package model;

import java.io.Serializable;
import java.util.Date;

public class Certificate implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private int studentId;
    private String studentName;
    private String courseName;
    private Date issueDate;
    private String certificateNumber;
    private String issuerName;
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    
    public Date getIssueDate() { return issueDate; }
    public void setIssueDate(Date issueDate) { this.issueDate = issueDate; }
    
    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }
    
    public String getIssuerName() { return issuerName; }
    public void setIssuerName(String issuerName) { this.issuerName = issuerName; }
    
    @Override
    public String toString() {
        return "Certificate{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", courseName='" + courseName + '\'' +
                ", issueDate=" + issueDate +
                ", certificateNumber='" + certificateNumber + '\'' +
                ", issuerName='" + issuerName + '\'' +
                '}';
    }
}
