package model;

import java.sql.Timestamp;

/**
 * Student model representing university students
 * Links to User for authentication
 */
public class Student {
    private int studentId;
    private int userId;
    private String studentNumber;
    private String fullName;
    private String email;
    private String university; // Makerere, MUST, etc.
    private String department;
    private String course;
    private int yearOfStudy;
    private String phoneNumber;
    private Timestamp registeredAt;
    
    // Constructors
    public Student() {}
    
    public Student(int userId, String studentNumber, String fullName, String email, 
                   String university, String department, String course, int yearOfStudy) {
        this.userId = userId;
        this.studentNumber = studentNumber;
        this.fullName = fullName;
        this.email = email;
        this.university = university;
        this.department = department;
        this.course = course;
        this.yearOfStudy = yearOfStudy;
    }
    
    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }
    
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getStudentNumber() {
        return studentNumber;
    }
    
    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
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
    
    public String getUniversity() {
        return university;
    }
    
    public void setUniversity(String university) {
        this.university = university;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getCourse() {
        return course;
    }
    
    public void setCourse(String course) {
        this.course = course;
    }
    
    public int getYearOfStudy() {
        return yearOfStudy;
    }
    
    public void setYearOfStudy(int yearOfStudy) {
        this.yearOfStudy = yearOfStudy;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public Timestamp getRegisteredAt() {
        return registeredAt;
    }
    
    public void setRegisteredAt(Timestamp registeredAt) {
        this.registeredAt = registeredAt;
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentNumber='" + studentNumber + '\'' +
                ", fullName='" + fullName + '\'' +
                ", university='" + university + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
